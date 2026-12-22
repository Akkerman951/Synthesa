# חיפוש תכנים ב־ListView

מארק דונוב · ThreeScreensTaskByMark

## מבנה הפרויקט

לחיצה על שדה החיפוש במסך Discover פותחת את ContentListActivity. הרשימה כוללת שבע יצירות מקטלוג הדוגמה. החיפוש מתבצע לפי שם היצירה או היוצר.

מסך My Collection מציג רק יצירות שסומנו כ־Completed במסך הפרטים. המחלקה CollectionStore שומרת את המצב ואת סימון המועדפים באופן מקומי באמצעות SharedPreferences. בחזרה ממסך הפרטים האוסף נטען מחדש. ביטול הסימון מסיר את היצירה מהאוסף ומשאיר אותה בקטלוג.

```mermaid
classDiagram
    MainActivity <|-- MyCollectionActivity
    DiscoverActivity ..> ContentListActivity : opens
    MainActivity <|-- DiscoverActivity
    DiscoverActivity ..> SampleCollection : createFeaturedContent
    MyCollectionActivity ..> SampleCollection : create
    MyCollectionActivity ..> CollectionStore : load
    ContentDetailsActivity ..> CollectionStore : saveCompleted
    ContentListActivity ..> SampleCollection : create
    SampleCollection ..> Content : creates
    ContentListActivity --> ContentAdapter : setAdapter
    ArrayAdapter~Content~ <|-- ContentAdapter
    ContentAdapter --> "0..*" Content : getItem
    ContentListActivity ..> ContentDetailsActivity : createIntent
    ContentDetailsActivity --> Content : displays
    class Content {
        +getTitle() String
        +getCreator() String
        +getRating() double
    }
    class ContentAdapter {
        +ContentAdapter(Context context, ArrayList~Content~ items)
        +getView(int position, View convertView, ViewGroup parent) View
    }
    class SampleCollection {
        +create() ArrayList~Content~$
    }
```

המתאם יורש מ־ArrayAdapter עם טיפוס Content. הוא מקבל את האוסף מהמסך וניגש לכל אובייקט לפי המיקום שלו. המודל מחזיק את הנתונים והמתאם קובע מה יוצג בשורה.

## מימוש

ב־onCreate של ContentListActivity נוצר חיבור למסך באמצעות ActivityContentListBinding. לאחר יצירת האוסף נוצר ContentAdapter שמקבל את המסך ואת הרשימה. הקריאה ל־binding.lvContent.setAdapter(adapter) מחברת ביניהם.

בכל בקשה לשורה המתודה getView מבצעת ארבע פעולות.

1. יוצרת שורה לפי item_content.xml באמצעות ItemContentBinding. הפרמטר false משאיר את הוספת השורה ל־ListView.
2. מקבלת את האובייקט באמצעות getItem(position).
3. מציגה את השם, היוצר והדירוג מתוך עשר עם ספרה אחת אחרי הנקודה.
4. מחזירה את שורש השורה באמצעות binding.getRoot().

בכל שינוי בטקסט של SearchView עוברים על הרשימה המקורית ומעדכנים את העותק שבמתאם לפי ההתאמות, ללא תלות באותיות גדולות או קטנות. ניקוי החיפוש מחזיר את כל שבע השורות. כשאין תוצאות מופיעה הודעה. לדוגמה, במיקום 2 ברשימה המלאה מוצג הסרט Interstellar של Christopher Nolan עם דירוג 9.8 מתוך 10. לחיצה על שורה מפעילה את setOnItemClickListener. המאזין לוקח את הפריט במיקום שנבחר ומעביר אותו בעזרת Intent למסך ContentDetailsActivity. המחלקה Content מממשת Serializable.

## צילום מסך

![רשימת התכנים בפעולה](ListView.png)
