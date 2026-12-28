[[lv.2] #131127 할인 행사](https://school.programmers.co.kr/learn/courses/30/lessons/131127?language=java)
---

- HashMap
- 메모리 자원 절약
    ```
    if(day>=10){
        String out = discount[day-10];
                
        if(sale.get(out) == 1){
            sale.remove(out);
        }else{
            sale.put(out, sale.get(out)-1);
        }
    }
    ```