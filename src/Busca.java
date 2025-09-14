import java.util.Comparator;

public class Busca<T> {

    private SearchObserver<T> observer;

    public void setObserver(SearchObserver<T> observer) {
        this.observer = observer;
    }

    private void notifyComparison(T current, T target, int index) {
        if (observer != null) observer.notifyComparison(current, target, index);
    }
    private void notifyFound(T element, int index) {
        if (observer != null) observer.notifyFound(element, index);
    }
    private void notifyNotFound(T target) {
        if (observer != null) observer.notifyNotFound(target);
    }

    public int linear(T[] array, T x){
        for(int i=0;i<array.length;i++){
            notifyComparison(array[i], x, i);
            if(x.equals(array[i])) {
                notifyFound(array[i], i);
                return i;
            }
        }
        notifyNotFound(x);
        return -1;        
    }

    public int linear(T[] array, T x, Comparator comparator){
        for(int i=0;i<array.length;i++){
            notifyComparison(array[i], x, i);
            if(comparator.compare(x,array[i])==0) {
                notifyFound(array[i], i);
                return i;
            }
        }
        notifyNotFound(x);
        return -1;        
    }

    public int binaria(T[] array, T x, Comparator<T> comparator){
        int inicio =0, fim = array.length-1;
        int meio;
        while(inicio<=fim){
            meio = (inicio+fim)/2;
            notifyComparison(array[meio], x, meio);
            int comparacao = comparator.compare(x, array[meio]);
            if(comparacao==0) {
                notifyFound(array[meio], meio);
                return meio;
            }
            if(comparacao<0)
                fim = meio-1;
            else
                inicio = meio+1;        
        }
        notifyNotFound(x);
        return -1;
    }

    public int binaria(T[] array, T x){
        return binaria(array, x, (a,b)->((Comparable<T>) a).compareTo(b));
    }

    public SearchObserver<T> getObserver() {
        return observer;
    }
}