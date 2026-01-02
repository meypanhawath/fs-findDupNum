import java.util.Arrays;

public class Main {
    static Object[] getDuplicatedObj(Object[] objects) {

        int count = 0;
        for (int i = 0; i < objects.length; i++) {
            for (int j = i + 1; j < objects.length; j++) {
                if (objects[i] == objects[j] ||
                        String.valueOf(objects[i]).equalsIgnoreCase(String.valueOf(objects[j]))) {

                    boolean alreadyCounted = false;
                    for (int k = 0; k < i; k++) {
                        if (objects[k] == objects[i] ||
                                String.valueOf(objects[k]).equalsIgnoreCase(String.valueOf(objects[i]))) {
                            alreadyCounted = true;
                            break;
                        }
                    }
                    if (!alreadyCounted) count++;
                }
            }
        }

        Object[] duplicateNum = new Object[count];
        int index = 0;
        for (int i = 0; i < objects.length; i++) {
            for (int j = i + 1; j < objects.length; j++) {
                if (objects[i] == objects[j] ||
                        String.valueOf(objects[i]).equalsIgnoreCase(String.valueOf(objects[j]))) {

                    boolean alreadyAdded = false;
                    for (int k = 0; k < index; k++) {
                        if (duplicateNum[k] == objects[i] ||
                                String.valueOf(duplicateNum[k]).equalsIgnoreCase(String.valueOf(objects[i]))) {
                            alreadyAdded = true;
                            break;
                        }
                    }

                    if (!alreadyAdded) duplicateNum[index++] = objects[i];
                }
            }
        }
        return duplicateNum;
    }


    public static void main(String[] args) {
        Object[] objs = {1, 3, 4, 3, 1, "H", "a", "h", 1.23, 3.14, 1.24, 1.23};
        /*getDuplicatedNum(numbers);*/
        System.out.println(Arrays.toString(getDuplicatedObj(objs)));

    }
}

