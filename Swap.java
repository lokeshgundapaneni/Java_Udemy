
class Box {
    int value;

    Box(int value) {
        this.value = value;
    }
}

class Swap{
    public static void swap(Box a, Box b) {
        int temp = a.value;
        a.value = b.value;
        b.value = temp;
        // This swap only affects the local references a and b, not the original objects.
    }

    public static void main(String[] args) {
        Box box1 = new Box(1);
        Box box2 = new Box(2);

        System.out.println("Before swap: box1 = " + box1.value + ", box2 = " + box2.value); // Output: 1, 2

        swap(box1, box2);

        System.out.println("After swap: box1 = " + box1.value + ", box2 = " + box2.value); // Output: 1, 2 (change)
    }
}

