import java.util.ArrayList;

class removeobj
{
    public static void main(String[] args)
    {
        ArrayList<String> list = new ArrayList<>();

        list.add("java");
        list.add("python");
        list.remove("java");

        System.out.println(list);
    }
}