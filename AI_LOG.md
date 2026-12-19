# AI Log — Lab 07

## เครื่องมือที่ใช้
- **Model:** Claude Opus 5.5 (`claude-opus-5-5`) โดย Anthropic ผ่าน claude.ai
- **วันที่:** 19 ธันวาคม 2026

## Prompt ที่ใช้

```
ช่วยทำ Lab 07 (Java) ให้หน่อย

## โจทย์ (จาก lecture 07: Parametric Polymorphism)
1. implement interface `Set` ของ Java Collections Framework (java.util.Set) โดยใช้ `HashMap` เก็บข้อมูลข้างใน
2. สร้าง class `Lab07` เพื่อทดสอบว่า set ที่เขียนทำงานถูกต้อง

## ข้อกำหนดของโจทย์ (ต้องทำตามเคร่งครัด)
- import **class** ได้แค่ `java.util.HashMap` ตัวเดียว
  ห้ามใช้ HashSet, ArrayList, TreeSet หรือ class อื่นใน java.util
- import **interface** ได้ไม่จำกัด เช่น Set, Collection, Iterator, Map
- method ที่โจทย์ไม่ได้พูดถึง (equals, hashCode, toArray) ไม่ต้อง implement จริง
  แค่ return ค่า default (false / 0 / null / array ว่าง) ให้ compile ผ่าน

## แนวทางที่ต้องการ
- สร้าง generic class `MySet<E> implements Set<E>`
- เก็บสมาชิกเป็น **key** ของ `HashMap<E, Boolean>` (value ใส่อะไรก็ได้ เช่น true)
  เพราะ key ของ map ไม่ซ้ำกันอยู่แล้ว ตรงกับนิยามของเซต
- method ที่ต้องเขียนจริง:
  - basic: size, isEmpty, contains, add, remove, clear
  - iterator: ใช้ `map.keySet().iterator()`
  - bulk: containsAll(Collection<?>), addAll(Collection<? extends E>),
    removeAll(Collection<?>), retainAll(Collection<?>)
  - toString: แสดงสมาชิกเช่น [a, b, c] (ช่วยตอนทดสอบ)
- ทำตาม spec ใน Java docs ให้ถูก เช่น
  - add คืน true ถ้าเพิ่มสำเร็จ, คืน false ถ้ามีอยู่แล้ว
  - remove คืน true ถ้าลบได้, คืน false ถ้าไม่มีสมาชิกนั้น
  - addAll / removeAll / retainAll คืน true ถ้าเซตมีการเปลี่ยนแปลง
- เขียน Javadoc ทุก method แบบ Lab 06 (@param, @return, requires:, effects:)

## class Lab07 (ทดสอบ)
ทดสอบไม่เกิน 4-7 ส่วน แต่ละบรรทัดพิมพ์ผลจริงคู่กับ "(expected ...)"
- add ตัวซ้ำแล้วขนาดไม่เพิ่ม
- remove ตัวที่ไม่มี (รวมถึงชนิดอื่น เช่น remove(261200) ใน Set<String>)
- contains, size, isEmpty, clear
- union / difference / intersection ด้วย addAll / removeAll / retainAll
- วนด้วย for-each loop (ทดสอบ iterator)
- ใช้กับชนิดอื่นด้วย เช่น MySet<Integer> เพื่อแสดงว่าเป็น generic

## รูปแบบโค้ด
- โค้ดเรียบง่าย อ่านเข้าใจง่าย comment ภาษาไทย
- โปรเจกต์ชื่อ 261200-2569-2-lab07 (เขียนใน IntelliJ IDEA)

## ผลลัพธ์ที่ต้องการ
1. MySet.java และ Lab07.java
2. AI_LOG.md บันทึกชื่อ model และ prompt ที่ใช้
```

## ผลลัพธ์ที่ได้
- `src/MySet.java` — `MySet<E> implements Set<E>` เก็บสมาชิกเป็น key ของ `HashMap<E, Boolean>`
- `src/Lab07.java` — ทดสอบ 5 ส่วน: add/size/isEmpty, contains/remove, clear,
  union/difference/intersection, for-each
- คอมไพล์และรันแล้ว ผลจริงตรงกับค่า expected ทุกบรรทัด
