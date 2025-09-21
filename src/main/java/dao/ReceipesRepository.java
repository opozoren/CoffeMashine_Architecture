package dao;

import utils.DbProperties;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReceipesRepository {
    private final DbProperties dbProperties;
    List<String> ungropedReceipes;

    public ReceipesRepository(DbProperties dbProperties) {
        this.dbProperties = dbProperties;
        this.ungropedReceipes = new ArrayList<>();
    }
    public List<String> findALL() throws IOException {
        try(var scanner = new Scanner(new File(dbProperties.getPathToIngridientsDb("RECEIPES_DB_PATH")))){
            while(scanner.hasNextLine()){
                ungropedReceipes.add(scanner.nextLine());
            }
            return ungropedReceipes;
        }catch (IOException e){
            throw new IOException("Cannot read file",e);
        }
    }
}
