package dao;



import utils.DbProperties;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class IngridientRepository {
    private final DbProperties dbProperties;
    List<String> ungropedIngridients;

    public IngridientRepository(DbProperties dbProperties) {
        this.dbProperties = dbProperties;
        ungropedIngridients = new ArrayList<>();
    }
    public List<String> findALL() throws IOException {
       try(var scanner = new Scanner(new File(dbProperties.getPathToIngridientsDb("INGRIDIENTS_DB_PATH")))){
           while(scanner.hasNextLine()){
               ungropedIngridients.add(scanner.nextLine());
           }
           return ungropedIngridients;
       }catch (IOException e){
           throw new IOException("Cannot read file",e);
       }
    }
}
