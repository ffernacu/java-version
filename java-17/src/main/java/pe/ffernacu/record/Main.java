package pe.ffernacu.record;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main
{
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args)
    {
        getRecord("myValue");
    }

    public static void getRecord(String value){
        ClaseRecord result = new ClaseRecord(value);
        log.info("{}", result);
    }

    public record ClaseRecord(String name){}
}
