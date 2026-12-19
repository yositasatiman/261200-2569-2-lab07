import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/**
 * เซตแบบ generic ที่เก็บข้อมูลไว้ใน HashMap
 * สมาชิกของเซตคือ key ของ map ส่วน value ใส่ true ไว้เฉย ๆ
 * (key ของ map ไม่ซ้ำกันอยู่แล้ว จึงตรงกับนิยามของเซต)
 *
 * @param <E> ชนิดของสมาชิกในเซต
 */
public class MySet<E> implements Set<E> {

    // ที่เก็บสมาชิก: key = สมาชิก, value = true (ไม่ได้ใช้)
    private final Map<E, Boolean> map;

    /**
     * สร้างเซตว่าง
     * effects: สร้างเซตที่ยังไม่มีสมาชิก
     */
    public MySet() {
        map = new HashMap<>();
    }

    // ===================== basic operations =====================

    /**
     * @return จำนวนสมาชิกในเซตนี้
     */
    @Override
    public int size() {
        return map.size();
    }

    /**
     * @return true ถ้าเซตนี้ไม่มีสมาชิกเลย
     */
    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    /**
     * @param o object ที่ต้องการตรวจ (เป็นชนิดอะไรก็ได้)
     * @return true ถ้า o เป็นสมาชิกของเซตนี้
     */
    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    /**
     * เพิ่มสมาชิกเข้าเซต
     * effects: ถ้า e ยังไม่อยู่ในเซต ให้เพิ่ม e เข้าไป
     *          ถ้ามีอยู่แล้ว เซตไม่เปลี่ยน
     * @param e สมาชิกที่ต้องการเพิ่ม
     * @return true ถ้าเพิ่มสำเร็จ (เซตเปลี่ยน), false ถ้ามี e อยู่แล้ว
     */
    @Override
    public boolean add(E e) {
        if (map.containsKey(e)) {
            return false;       // มีอยู่แล้ว ไม่ต้องเพิ่มซ้ำ
        }
        map.put(e, true);
        return true;
    }

    /**
     * ลบสมาชิกออกจากเซต
     * effects: ถ้า o อยู่ในเซต ให้ลบ o ออก ถ้าไม่มี เซตไม่เปลี่ยน
     * @param o object ที่ต้องการลบ (เป็นชนิดอะไรก็ได้)
     * @return true ถ้าลบได้ (เซตเปลี่ยน), false ถ้าไม่มี o ในเซต
     */
    @Override
    public boolean remove(Object o) {
        if (!map.containsKey(o)) {
            return false;       // ไม่มีสมาชิกนี้ ไม่ต้องทำอะไร
        }
        map.remove(o);
        return true;
    }

    /**
     * ลบสมาชิกทั้งหมด
     * effects: ทำให้เซตนี้เป็นเซตว่าง
     */
    @Override
    public void clear() {
        map.clear();
    }

    /**
     * @return iterator สำหรับวนดูสมาชิกทุกตัวในเซต (ไม่รับประกันลำดับ)
     *         การเรียก remove() ของ iterator จะลบสมาชิกออกจากเซตนี้ด้วย
     */
    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    // ===================== bulk operations =====================

    /**
     * ตรวจว่าเซตนี้เป็น superset ของ c หรือไม่ (this ⊇ c)
     * requires: c ไม่เป็น null
     * @param c collection ที่ต้องการตรวจ
     * @return true ถ้าสมาชิกทุกตัวของ c อยู่ในเซตนี้
     */
    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    /**
     * union: this ← this ∪ c
     * requires: c ไม่เป็น null
     * effects: เพิ่มสมาชิกทุกตัวของ c ที่ยังไม่อยู่ในเซตนี้
     * @param c collection ของสมาชิกที่ต้องการเพิ่ม
     * @return true ถ้าเซตนี้เปลี่ยนแปลง
     */
    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for (E e : c) {
            if (add(e)) {
                changed = true;
            }
        }
        return changed;
    }

    /**
     * difference: this ← this − c
     * requires: c ไม่เป็น null
     * effects: ลบสมาชิกของเซตนี้ที่อยู่ใน c ออกทั้งหมด
     * @param c collection ของสมาชิกที่ต้องการลบ
     * @return true ถ้าเซตนี้เปลี่ยนแปลง
     */
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for (Object o : c) {
            if (remove(o)) {
                changed = true;
            }
        }
        return changed;
    }

    /**
     * intersection: this ← this ∩ c
     * requires: c ไม่เป็น null
     * effects: เก็บไว้เฉพาะสมาชิกที่อยู่ใน c ด้วย ที่เหลือลบออก
     * @param c collection ของสมาชิกที่ต้องการเก็บไว้
     * @return true ถ้าเซตนี้เปลี่ยนแปลง
     */
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        // ต้องลบผ่าน iterator เท่านั้น
        // ถ้าลบระหว่างวน for-each จะเกิด ConcurrentModificationException
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            if (!c.contains(e)) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    // ===================== แสดงผล =====================

    /**
     * @return สมาชิกทั้งหมดในรูป [a, b, c] (ไม่รับประกันลำดับ)
     */
    @Override
    public String toString() {
        String result = "[";
        boolean first = true;
        for (E e : this) {
            if (!first) {
                result += ", ";
            }
            result += e;
            first = false;
        }
        return result + "]";
    }

    // ===================== method ที่โจทย์ไม่ได้ให้ทำ =====================
    // คืนค่า default เพื่อให้ compile ผ่านเท่านั้น

    /**
     * ไม่ได้ implement (โจทย์ไม่ได้กำหนด)
     * @return array ว่างเสมอ
     */
    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    /**
     * ไม่ได้ implement (โจทย์ไม่ได้กำหนด)
     * @param a array ที่ส่งเข้ามา
     * @param <T> ชนิดของสมาชิกใน array
     * @return a ตัวเดิม โดยไม่แก้ไข
     */
    @Override
    public <T> T[] toArray(T[] a) {
        return a;
    }

    /**
     * ไม่ได้ implement (โจทย์ไม่ได้กำหนด)
     * @param o object ที่จะเปรียบเทียบ
     * @return false เสมอ
     */
    @Override
    public boolean equals(Object o) {
        return false;
    }

    /**
     * ไม่ได้ implement (โจทย์ไม่ได้กำหนด)
     * @return 0 เสมอ
     */
    @Override
    public int hashCode() {
        return 0;
    }
}
