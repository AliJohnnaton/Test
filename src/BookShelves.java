import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookShelves {

    private static final  int SHELVES_COUNT=5;

    public static List<List<String>> distributeBooks(List<String> books){
        List<String> sortedBooks=new ArrayList<>(books);
        Collections.sort(sortedBooks);

        List<List<String>> shelves=new ArrayList<>(SHELVES_COUNT);

        int total=sortedBooks.size();
        int baseSize=total/SHELVES_COUNT;
        int reminder=total%SHELVES_COUNT;

        int index=0;

        for (int i=0;i<SHELVES_COUNT;i++){
            int shelfSize=baseSize+(i<reminder?1:0);
            List<String> shelf= new ArrayList<>();

            for (int j = 0; j < shelfSize; j++) {
                shelf.add(sortedBooks.get(index++));
            }

            shelves.add(shelf);
        }
        return shelves;
    }
    public static void main(String[]args){
        List<String> books=List.of(
                "Война и мир","Гарри Поттер","Властелин колец","Хоббит","Ходящие в ночи","Команда скелетов",
                "Страна чудес смертников"
        );
        List<List<String>> result=distributeBooks(books);
        System.out.println(result);

    }

}

