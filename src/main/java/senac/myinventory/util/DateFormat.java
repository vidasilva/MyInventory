package senac.myinventory.util;

public class DateFormat {

    public static String javaToSql(String javaDate) {
        String[] chunks = javaDate.split("/");
        String sqlDate = chunks[2] + "-" + chunks[1] + "-" + chunks[0];
        return sqlDate;
    }
    
    public static String sqlToJava(String sqlDate) {
        String[] chunks = sqlDate.split("-");
        String javaDate = chunks[2] + "/" + chunks[1] + "/" + chunks[0];
        return javaDate;
    }
}
