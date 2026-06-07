package com.sdet;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class TestDataUtils {

    public static List<String> removeDuplicateStatuses(List<String> statuses){
        Set <String> seen = new LinkedHashSet<>(statuses); //A Set by definition cannot contain duplicates. LinkedHashSet preserves insertion order, unlike a HashSet which doesn't preserve the insertion order.
        return new ArrayList<>(seen);
    }

    public static boolean compareStrings(String expected, String actual){
        return expected.equals(actual);
    }

    public static String loadConfig(String filePath){
        try{
            return new String(java.nio.file.Files.readAllBytes(
                    java.nio.file.Paths.get(filePath)
            ));
        }catch (Exception e){
            throw new RuntimeException(
                    "Failed to load config from: " + filePath, e
            );
        }
    }

    public static void main(String[] args){
        List<String> statuses = new ArrayList<>();
        statuses.add("Pass");
        statuses.add("Fail");
        statuses.add("Pass");
        statuses.add("Skip");
        statuses.add("Fail");

        List<String> result = removeDuplicateStatuses(statuses);
        System.out.println("Duplicated " + result);

        String expected = new String("Pass");

        String actual = new String("Pass");

        System.out.println("== result: " + (expected == actual)); //both expected and actual have the same values, but since the NEW keyword is being used it creates a brand new object, bypassing the string pool.
        // If the keyword new wasn't used here "Pass" would be put in a string pool for memory saving. So this returns false
        System.out.println(".equals() result: " + compareStrings(expected, actual)); // because we are using the .equals() method here, it's only looking at the values inside an objcet. This retrns true

    }

}
