
package com.superx.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.api.Authentication;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.superx.Model.UserModel;

public class AuthDatabase {

    static Firestore db = FirestoreClient.getFirestore();
    static final String userCollectionName = "User_login";

    public static void addUsertofirebase(UserModel obj) {

        Map<String, Object> userData = new HashMap<>();
        userData.put("userId", obj.getUserId());
        userData.put("fullName", obj.getFullName());
        userData.put("email", obj.getEmail());
        userData.put("userType", obj.getUserType());

        try {
            db.collection(userCollectionName).document(obj.getEmail()).set(userData);
            System.out.println("Data Added");
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
    static public Map<String, Object> dataOfUser ;
    public Map<String, Object> checkUser(String id) {
        dataOfUser= new HashMap<>();
        ApiFuture<DocumentSnapshot> refDec = db.collection(userCollectionName).document(id).get();
        try {
            if (refDec.get().exists()) {
                String role = refDec.get().getString("userType");
                String email = refDec.get().getString("email");
                System.out.println(role);
                String username=refDec.get().getString("fullName");
                dataOfUser.put("type", role);
                dataOfUser.put("email", email);
                dataOfUser.put("username", username);
                return dataOfUser;
            }
        } catch (Exception e) {
            System.out.println("Data Cheking User in Log in age 45");
            e.getStackTrace();

        }
        return dataOfUser;
    }


    public static List<Map<String, Object>> getAllUserData() {

        List<Map<String, Object>> data = new ArrayList<>();

        try {
            // Query Firestore where type is user
            ApiFuture<QuerySnapshot> docRef = db.collection("User_login").get();
            List<QueryDocumentSnapshot> docs = docRef.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                Map<String, Object> userData = new HashMap<>();

                String email = doc.getString("email");
                String name = doc.getString("fullName");
                String type = doc.getString("userType");

                userData.put("username", name);
                userData.put("email", email);
                userData.put("type", type);

                data.add(userData);
            }

        } catch (Exception e) {
            System.out.println("Exception in fetching user data: " + e.getMessage());
        }

        return data;
    }


    // public static List<Map<String,Object>> getAllUserData(){

    // List<Map<String, Object>> data = new ArrayList<>();

    // try{
    // ApiFuture<QuerySnapshot> docRef=
    // db.collection("name").whereEqualTo("type","user").get();
    // List<QueryDocumentSnapshot> docs=docRef.get().getDocuments();

    // for(int i = 0; i < docs.size(); i++){

    // Map<String,Object> userData = new HashMap<>();
    // String email = docs.get(i).getString("email");
    // String name = docs.get(i).getString("fullName");
    // String type=docs.get(i).getString("userType");

    // userData.put("username", name);
    // userData.put("email", email);
    // userData.put("type", type);

    // data.add(userData);

    // }
    // return data;

    // }catch(Exception e ){
    // System.out.println("exception in data getting");
    // }
    // return data;

    // }
}
// package com.superx.Controller;

// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;

// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.DocumentSnapshot;
// import com.google.cloud.firestore.Firestore;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.google.cloud.firestore.QuerySnapshot;
// import com.google.firebase.cloud.FirestoreClient;
// import com.superx.Model.UserModel;

// public class AuthDatabase {

//     static Firestore db = FirestoreClient.getFirestore();
//     static final String userCollectionName = "User_login";

//     public static void addUsertofirebase(UserModel obj) {

//         Map<String, Object> userData = new HashMap<>();
//         userData.put("userId", obj.getUserId());
//         userData.put("fullName", obj.getFullName());
//         userData.put("email", obj.getEmail());
//         userData.put("userType", obj.getUserType());

//         try {
//             db.collection(userCollectionName).document(obj.getEmail()).set(userData);
//             System.out.println("Data Added");
//         } catch (Exception e) {
//             // TODO: handle exception
//         }

//     }

//     public Map<String, Object> checkUser(String id) {
//         Map<String, Object> dataOfUser = new HashMap<>();
//         ApiFuture<DocumentSnapshot> refDec = db.collection(userCollectionName).document(id).get();
//         try {
//             if (refDec.get().exists()) {
//                 String role = refDec.get().getString("userType");
//                 String email = refDec.get().getString("email");
//                 System.out.println(role);
//                 dataOfUser.put("type", role);
//                 dataOfUser.put("email", email);
//                 return dataOfUser;
//             }
//         } catch (Exception e) {
//             System.out.println("Data Cheking User in Log in age 45");
//             e.getStackTrace();

//         }
//         return dataOfUser;
//     }

//     public static List<Map<String, Object>> getAllUserData() {

//         List<Map<String, Object>> data = new ArrayList<>();

//         try {
//             // Query Firestore where type is user
//             ApiFuture<QuerySnapshot> docRef = db.collection("User_login").get();
//             List<QueryDocumentSnapshot> docs = docRef.get().getDocuments();

//             for (QueryDocumentSnapshot doc : docs) {
//                 Map<String, Object> userData = new HashMap<>();

//                 String email = doc.getString("email");
//                 String name = doc.getString("fullName");
//                 String type = doc.getString("userType");

//                 userData.put("username", name);
//                 userData.put("email", email);
//                 userData.put("type", type);

//                 data.add(userData);
//             }

//         } catch (Exception e) {
//             System.out.println("Exception in fetching user data: " + e.getMessage());
//         }

//         return data;
//     }

// }