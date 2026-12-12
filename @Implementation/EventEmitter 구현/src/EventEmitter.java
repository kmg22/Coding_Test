import java.util.*;

@FunctionalInterface
interface Listener {
    void execute(String data);
}

public class EventEmitter {
    private final Map<String, List<Listener>> events = new HashMap<>();
    
    public void on(String event, Listener listener){
        events.computeIfAbsent(
            event, key->new ArrayList<>()
        ).add(listener);
    }

    public void emit(String event, String data){
        List<Listener> listeners = events.get(event);

        if(listeners == null) return;

        // 이벤트 도중 Listener 추가/삭제 고려
        for(Listener listener : new ArrayList<>(listeners)){
            listener.execute(data);
        }
    }

    public void off(String event, Listener listener){
        List<Listener> listeners = events.get(event);

        if(listeners == null) return;

        listeners.remove(listener);
    }

    public static void main(String[] args) throws Exception {
        EventEmitter emitter = new EventEmitter();

        Listener listener1 = data -> System.out.println(data);
        Listener listener2 = data -> System.out.println("LOG: " + data);

        emitter.on("message", listener1);
        emitter.on("message", listener2);

        emitter.emit("message", "hello");

        emitter.off("message", listener1);

        emitter.emit("message", "world");
    }
}
