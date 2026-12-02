# AI Collaboration Log (`AI_Log`)

**Project:** Object-Oriented RPG Character, Jobs & Accessories System (Java)  
**Date:** December 2, 2026

---

## 1. Initial Class Design & Deep Copy Concepts
* **Prompt / Objective:** ออกแบบโครงสร้างคลาสพื้นฐานสำหรับตัวละคร RPG (`RPGCharacter`) และอุปกรณ์สวมใส่ (`Equipment`, `Sword`, `Shield`) ที่รองรับการอัปเลเวล การคำนวณพลังโจมตี/ป้องกัน และผลกระทบต่อความเร็วในการวิ่ง รวมถึงทำความเข้าใจการทำ Deep Copy
* **AI Output & Key Concepts:**
    * ใช้หลัก **Inheritance** (`Equipment` เป็น Abstract Class แม่ของ `Sword` และ `Shield`) และ **Composition** (`RPGCharacter` ถือ Reference ของอาวุธและโล่)
    * อธิบายความแตกต่างระหว่าง **Shallow Copy** กับ **Deep Copy** พร้อมออกแบบ Copy Constructor และ Polymorphic `copy()` method เพื่อป้องกันการแชร์ Reference ของอุปกรณ์ระหว่างตัวละคร

## 2. Dynamic Stat Calculation & Combat Mechanics (Lab 1)
* **Prompt / Objective:** แก้ปัญหาค่าพลังของตัวละครไม่อัปเดตตามเมื่อสั่ง `sword.levelUP()` และตรวจสอบความถูกต้องของเมธอดต่อสู้ (`attack()`, `slash()`, `getAttacked()`, `unequipWeapon()`)
* **Issues Resolved & Implementation:**
    * เปลี่ยนจากการบวกค่าพลังแบบตายตัวตอนสวมใส่ มาเป็นการคำนวณสดใน Getter (`getDamage()`, `getDefense()`, `getRunSpeed()`)
    * แก้ไขบั๊กในเมธอดต่อสู้ ได้แก่ ป้องกัน `NullPointerException` ใน `attack()`, แก้เงื่อนไขตรวจสอบ Mana ใน `slash()` จาก `mn < 10` เป็น `mn >= 10`, และแก้ไข `getAttacked()` ให้เช็กการตายจาก `hp <= 0` แทน `mn <= 0`

## 3. Interface Architecture for Jobs & Accessories (Lab 2 Extension)
* **Prompt / Objective:** ต่อยอดโค้ดแลปเดิมให้รองรับระบบอาชีพ (Jobs) และเครื่องประดับ (Accessories) โดยออกแบบชุด Interfaces และระบุระดับการเข้าถึง (Access Modifiers) ของเมธอด
* **AI Output & Key Concepts:**
    * แยกโครงสร้างออกเป็น 2 กลุ่มหลัก:
        1. **Character & Jobs:** `RPGCharacter` (Base Interface), `Knight` (สายนักดาบ มีสกิล `slashTo`, `guard`), และ `Wizard` (สายจอมเวท มีสกิล `castFireballTo`, `heal`)
        2. **Accessories:** `RPGAccessory` (Base Interface), `Ring`, และ `Gorget`
    * สรุปการใช้ `public` สำหรับเมธอดใน Interface และเมธอดที่ `@Override` ในคลาสลูก ส่วนเมธอดช่วยคำนวณภายในใช้ `protected` หรือ `private`

## 4. Centralized Stat Recalculation & Class-Specific Effects
* **Prompt / Objective:** รวม Logic การคำนวณโบนัสจากอุปกรณ์และเครื่องประดับ (`SteelGorget`, `EldenRing`) ไว้ที่จุดเดียวเพื่อลดความซ้ำซ้อนของโค้ด และกำหนดเงื่อนไขพิเศษให้ `EldenRing` เพิ่มโบนัสดาเมจเฉพาะตัวละครที่เป็น `Spellcaster`
* **Implementation & Refinements:**
    * สร้างเมธอดกลาง `recalculateStats()` ใน Abstract Class `Character` เพื่อรีเซ็ตและคำนวณ `totalDamage`, `totalDefense` และ `currentRunSpeed` ใหม่ทุกครั้งที่มีการสวมใส่ (`equip`), ถอด (`unequip`) หรืออัปเลเวล (`levelUP`)
    * ใช้ `instanceof Spellcaster` ใน `recalculateStats()` เพื่อตรวจสอบเงื่อนไขการให้โบนัสดาเมจจาก `EldenRing` เฉพาะอาชีพสายเวท และแยกการจัดการ `mn` ไว้ใน `equipAccessory()` / `unequipAccessory()` เพื่อไม่ให้ `recalculateStats()` รีเซ็ต Mana ระหว่างต่อสู้
    * สร้างเมธอดช่วย `consumeMana(double cost)` ใน `Character` เพื่อลดโค้ดซ้ำซ้อนในสกิลของ `Spellcaster` และ `Crusader` และปรับให้สกิลส่งความเสียหายผ่าน `a.getAttacked(...)` เพื่อให้หักลบค่าป้องกันและสถานะ `guard()` ได้ถูกต้อง

## 5. Integration Testing (`Main.java`)
* **Prompt / Objective:** สร้างชุดทดสอบจำลองการต่อสู้ระหว่าง `Albus Dumbledore` (`Spellcaster`) และ `Draco Malfoy` (`Crusader`) พร้อมไอเทม `Deathly Hallows`, `Black Gorget Of Esan`, `Excalibur`, `Aegis` และ `meedEto`
* **Test Coverage:** ทดสอบการสวมใส่และถอดอาวุธ/เครื่องประดับ, เงื่อนไขโบนัสดาเมจเฉพาะอาชีพของ `EldenRing`, การลดความเสียหาย 50% จาก `guard()`, การใช้สกิลโจมตี (`castFireballTo`, `slashTo`) และการฟื้นฟูพลัง (`heal`)