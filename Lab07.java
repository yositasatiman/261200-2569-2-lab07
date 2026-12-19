import java.util.Set;

/**
 * ทดสอบความถูกต้องของ MySet
 * แต่ละบรรทัดพิมพ์ผลจริงคู่กับค่าที่ควรได้ (expected ...)
 */
public class Lab07 {

    /**
     * จุดเริ่มต้นโปรแกรม
     * effects: พิมพ์ผลการทดสอบ MySet ออกทางหน้าจอ
     * @param args ไม่ได้ใช้
     */
    public static void main(String[] args) {

        // ----- 1. add / size / isEmpty -----
        System.out.println("=== 1. add, size, isEmpty ===");
        Set<String> s = new MySet<>();
        System.out.println("isEmpty() = " + s.isEmpty() + " (expected true)");
        System.out.println("add(\"hello\") = " + s.add("hello") + " (expected true)");
        System.out.println("add(\"world\") = " + s.add("world") + " (expected true)");
        System.out.println("add(\"hello\") = " + s.add("hello") + " (expected false, ซ้ำ)");
        System.out.println("size() = " + s.size() + " (expected 2)");
        System.out.println("isEmpty() = " + s.isEmpty() + " (expected false)");

        // ----- 2. contains / remove -----
        System.out.println("\n=== 2. contains, remove ===");
        System.out.println("contains(\"world\") = " + s.contains("world") + " (expected true)");
        System.out.println("contains(\"java\") = " + s.contains("java") + " (expected false)");
        System.out.println("remove(\"hello\") = " + s.remove("hello") + " (expected true)");
        System.out.println("remove(\"hello\") = " + s.remove("hello") + " (expected false, ลบไปแล้ว)");
        System.out.println("remove(261200) = " + s.remove(261200) + " (expected false, คนละชนิด)");
        System.out.println("set = " + s + " (expected [world])");

        // ----- 3. clear -----
        System.out.println("\n=== 3. clear ===");
        s.clear();
        System.out.println("size() = " + s.size() + " (expected 0)");
        System.out.println("isEmpty() = " + s.isEmpty() + " (expected true)");

        // ----- 4. union / difference / intersection -----
        // a = {1, 2, 3}, b = {3, 4}
        System.out.println("\n=== 4. union, difference, intersection ===");
        Set<Integer> union = makeSet(1, 2, 3);
        System.out.println("{1,2,3}.addAll({3,4}) = " + union.addAll(makeSet(3, 4)) + " (expected true)");
        System.out.println("union = " + union + " (expected [1, 2, 3, 4])");
        System.out.println("addAll({1,2}) = " + union.addAll(makeSet(1, 2)) + " (expected false, มีครบแล้ว)");

        Set<Integer> diff = makeSet(1, 2, 3);
        System.out.println("{1,2,3}.removeAll({3,4}) = " + diff.removeAll(makeSet(3, 4)) + " (expected true)");
        System.out.println("difference = " + diff + " (expected [1, 2])");
        System.out.println("removeAll({9}) = " + diff.removeAll(makeSet(9)) + " (expected false)");

        Set<Integer> inter = makeSet(1, 2, 3);
        System.out.println("{1,2,3}.retainAll({3,4}) = " + inter.retainAll(makeSet(3, 4)) + " (expected true)");
        System.out.println("intersection = " + inter + " (expected [3])");
        System.out.println("retainAll({3}) = " + inter.retainAll(makeSet(3)) + " (expected false)");

        System.out.println("{1,2,3}.containsAll({1,3}) = "
                + makeSet(1, 2, 3).containsAll(makeSet(1, 3)) + " (expected true)");
        System.out.println("{1,2,3}.containsAll({1,4}) = "
                + makeSet(1, 2, 3).containsAll(makeSet(1, 4)) + " (expected false)");

        // ----- 5. iterator (for-each) -----
        System.out.println("\n=== 5. for-each (iterator) ===");
        Set<Integer> nums = makeSet(10, 20, 30);
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        System.out.println("ผลรวม = " + sum + " (expected 60)");
    }

    /**
     * สร้าง MySet<Integer> จากตัวเลขที่ให้มา
     * effects: สร้างเซตใหม่ที่มีสมาชิกเป็นตัวเลขทุกตัวใน nums
     * @param nums ตัวเลขที่จะใส่ในเซต
     * @return เซตใหม่ที่มีสมาชิกเป็น nums (ตัวซ้ำถูกตัดทิ้ง)
     */
    private static Set<Integer> makeSet(int... nums) {
        Set<Integer> set = new MySet<>();
        for (int n : nums) {
            set.add(n);
        }
        return set;
    }
}
