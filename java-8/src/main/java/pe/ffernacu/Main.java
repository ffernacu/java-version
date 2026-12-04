package pe.ffernacu;

import ch.qos.logback.core.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;


@SpringBootApplication
public class Main implements CommandLineRunner{

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args){
        ofNullable_Filter_OrElse(new Model(3,"ACTIVE"));
        //findFirst_orElseThrow(Arrays.asList("b", "a","c"));
        //bynaryOperator(1,2);
        //predicateFilter2("adrian");
        //predicateFilter(List.of(1,10,11));
        //predicate(11);
        //consumerAccept2(List.of(new Model(1,null)));
        //consumerAccept(123);
        //biFunctionApply(5,6);
        //functionApply(10);
        //functionApply2(1);
        //functionAndThenApply(10);
    }

    Function<Integer, Integer> addIntegerFunction = number -> number + 1;

    private void functionApply(Integer number){
        log.info("{}", addIntegerFunction.apply(number));
    }

    private void functionApply2(Integer number){
        List<Integer> integerList = Arrays.asList(number, number + 1, number + 2);
        integerList.stream()
                .map(addIntegerFunction)
                .collect(Collectors.toList())
                .forEach(e -> log.info("{}", e));
    }

    Function<Integer, Integer> multipleIntegerFunction = number -> number * 10;

    private void functionAndThenApply(Integer number){
        log.info("{}", addIntegerFunction.andThen(multipleIntegerFunction).apply(number));
    }

    private void biFunctionApply(Integer arg1, Integer arg2){
        BiFunction<Integer,Integer,String> concatTwoValues = (a, b) -> {
            log.info("logic funcional");
            return a+b.toString();
        };
        log.info(concatTwoValues.apply(arg1,arg2));
    }

    private void consumerAccept(Integer arg1){
        Consumer<Integer> processData = a -> log.info("{}",a+1);
        processData.accept(arg1);
    }

    private void consumerAccept2(List<Model> list){
        list.forEach(model -> {
            model.setName("name");
            log.info("{}", model);
        });
    }

    private boolean predicate(Integer value){
        Predicate<Integer> validateValue = a -> {
            boolean result = a > 10;
            log.info("{}", result);
            return result;
        };
        return validateValue.test(value);
    }

    private List<Integer> predicateFilter(List<Integer> list){
        List<Integer> result = list.stream().filter(integer -> integer > 10).collect(Collectors.toList());
        log.info("{}", result);
        return result;
    }

    private boolean predicateFilter2(String value){
        Predicate<String> validStartLetter = argument -> argument.startsWith("a");
        Predicate<String> validIsBlank = argument -> !argument.trim().isEmpty();
        Predicate<String> validEndLetter = argument -> argument.endsWith("n");
        boolean result = validStartLetter.and(validIsBlank).and(validEndLetter).test(value);
        log.info("{}", result);
        return result;
    }

    private void bynaryOperator(Integer a , Integer b){
        BinaryOperator<Integer> cal = (argument, argument2) -> {
          if(argument > 0 && argument2 > 0){
              log.info("argumentos positivos");
              return argument + argument2;
          }
          else return 0;
        };
        log.info("{}", cal.apply(a,b));
    }


    public void findFirst_orElseThrow(List<String> values){
        String result =  values.stream()
                .filter(Objects::nonNull)
                .filter(p -> p.startsWith("d") )
                .findFirst()
                //orElseThrow devuelve el valor encontrado caso contrario devuelve la excepcion
                .orElseThrow(() -> new IllegalArgumentException("No se encuentra valor"));
        log.info("valor: {}",result);
    }

    public void ofNullable_IfPresent(String value){
        Optional.ofNullable(value) //corta el proceso y retorna Optional.Empty()
                .ifPresent(a -> log.info("valor: {}", a));
    }

    public void ofNullable_Filter_OrElse(Model model) {
        Model result = Optional.ofNullable(model)
                .filter(val -> "ACTIVE".equals(val.getName()))
                .orElse(buscarModel());
        log.info("{}", result);
    }

    public Model buscarModel(){
        return new Model(2, "ACTIVE");
    }
}