package JavaProgrames;

public class util {
    static int data;
    static String name;

    static void setData(int data){
        util.data = data;
    }
    static int getData(){
        return data;
    }
    static void setName(String name){
        util.name = name; // 'this' cannot be used in a static context
    }

    static String getName(){
        return name;
    }

    private util(){

    }
}
