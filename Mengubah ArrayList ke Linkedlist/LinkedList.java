package session_6.eng;
import java.util.LinkedList; // mengganti import ArrayList menjadi LinkedList

public class SampleLinkedList {
    public static void main(String[] args) {
        // mengganti ArrayList menjadi LinkedList
        LinkedList<String> students = new LinkedList<String>();

        // menambahkan data ke dalam list
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); // mengambil nilai tertentu berdasarkan index
        System.out.print(students.size()); // jumlah data (panjang) linked list

        for (String name:students) { // perulangan foreach di JAVA
            System.out.println(name);
        }

        students.remove(3); // menghapus Joseph, lalu Neva menggantikan index-nya
        for (String name:students) { // menampilkan data setelah penghapusan
            System.out.println(name);
        }

        students.set(3,"Dalia"); // mengganti data pada index ke-3 (Neva) menjadi Dalia
        for (String name:students) { // menampilkan data setelah diubah
            System.out.println(name);
        }

        // method tambahan yang hanya ada di LinkedList (tidak ada di ArrayList)
        students.addFirst("Budi");  // menambahkan data di awal list
        students.addLast("Siti");   // menambahkan data di akhir list
        students.removeFirst();     // menghapus data pertama
        students.removeLast();      // menghapus data terakhir
        System.out.println(students.getFirst()); // mengambil data pertama
        System.out.println(students.getLast());  // mengambil data terakhir

        students.clear(); // menghapus seluruh data di dalam list
        System.out.print(students.size()); // menampilkan jumlah data setelah dikosongkan
    }
}
