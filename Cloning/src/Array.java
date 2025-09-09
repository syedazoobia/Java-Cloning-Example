
import java.util.Arrays;

public class Array implements Cloneable {
    int[] an_array;
    int value;

    public Array() {
        this.an_array = new int[] { 5,6,7};
        this.value = 28;
    }

    public void increment() {
        for (int i = 0; i < an_array.length; i++) {
            an_array[i]++;
        }
        value++;
    }

    @Override
    public String toString() {
        return "Value: " + value + "\nArray: " + Arrays.toString(an_array)+"\n";
    }

    @Override
    public Array clone() throws CloneNotSupportedException {
        Array cloned = (Array) super.clone();
        cloned.an_array = this.an_array.clone(); 
        return cloned;
    }
}
