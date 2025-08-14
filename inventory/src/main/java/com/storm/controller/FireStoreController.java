package com.storm.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.storm.model.ClothingModel;
import com.storm.model.ElectronicsModel;
import com.storm.model.GroceryModel;
import com.storm.model.PharmaModel;

public class FireStoreController {
    
    public static Firestore fireDB;

    public void addData(String Collection, Map<String,Object> mapData) throws InterruptedException , ExecutionException {
        
                DocumentReference document_docRef = fireDB.collection(Collection).document();
                ApiFuture<WriteResult> document_result = document_docRef.set(mapData);
                document_result.get();

    }

    public List<ClothingModel> getClothingDataList(String doctrack_collection) {
        try {
            CollectionReference doctrack_colRef = fireDB.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<ClothingModel> mainOfficeList_dataList = new ArrayList<>();
          
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                System.out.println("Documents : " + doctrack_documents);
                ClothingModel model = doctrack_document.toObject(ClothingModel.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
         }
         return null;
    }
    public List<PharmaModel> getPharmaDataList(String doctrack_collection) {
        try {
            CollectionReference doctrack_colRef = fireDB.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<PharmaModel> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                PharmaModel model = doctrack_document.toObject(PharmaModel.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
            
         }
         return null;
    }
    public List<ElectronicsModel> getElectronicsDataList(String doctrack_collection) {
        try {
            CollectionReference doctrack_colRef = fireDB.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<ElectronicsModel> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                ElectronicsModel model = doctrack_document.toObject(ElectronicsModel.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
            
         }
         return null;
    }
    public List<GroceryModel> getGroceryDataList(String doctrack_collection) {
        try {
            CollectionReference doctrack_colRef = fireDB.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<GroceryModel> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                GroceryModel model = doctrack_document.toObject(GroceryModel.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
            
         }
         return null;
    }



}
