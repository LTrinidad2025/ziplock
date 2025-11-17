package ziplock;

import java.util.ArrayList;
import java.util.List;

public class Zipper {
    public <T> List<T> zip(List<T> list1, List<T> list2){
        int smaller = (list1.size() < list2.size()) ? list1.size() : list2.size();
        int larger = (list1.size() > list2.size()) ? list1.size() : list2.size();
        int remaining = larger - smaller;
        List<T> retList = new ArrayList<>();
        for(int i = 0; i < smaller; i++){
            retList.add(list1.get(i));
            retList.add(list2.get(i));
        }
        if(remaining > 0){
            for(int i = 0; i < remaining; i++){
                if(list1.size() > list2.size()){
                    retList.add(list1.get(smaller + i));
                }else{
                    retList.add(list2.get(smaller + i));
                }
            }
        }
        return retList;
    }
}
