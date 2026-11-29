package com.example.utils;

import com.example.modelClass.ProductionBatch;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.ArrayList;

public class BinaryFileUtil {



    public static boolean saveBatch(ProductionBatch batch , String filename){
        File file = new File(filename);
        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
                    if (file.exists()){

                    fos = new FileOutputStream(file,true);
                    oos = new ObjectOutputStream(fos);
                    }
                    else{
                        fos = new FileOutputStream(file);
                        oos = new ObjectOutputStream(fos);

                    }

                    oos.writeObject(batch);
                    oos.close();
                    return true;

    }catch (Exception e ){
            e.printStackTrace();
            return false;

        }
    }

    public static ObservableList<ProductionBatch> loadBatches(String filename){
        ArrayList<ProductionBatch> batchList = new ArrayList<>();
        File file = new File(filename);

        try {
            FileInputStream  fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true){
                try {
                    ProductionBatch b = (ProductionBatch) ois.readObject();
                    batchList.add(b);


                }catch (Exception e){
                    ois.close();
                    break;
                }
            }
        }catch (Exception e){
            System.out.println("No Existing File Found");

        }
        return FXCollections.observableArrayList(batchList);
    }


}
