package info.melikarashidifard.shopapplication.viewmodel

import android.provider.ContactsContract.CommonDataKinds.Email
import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import info.melikarashidifard.shopapplication.model.UserModel

class AuthViewModel: ViewModel(){
    private val auth = Firebase.auth

    private val fireStore = Firebase.firestore

    fun login(email: String, password: String, onResult: (Boolean,String?)->Unit){
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful){
                    onResult(true,null)
                }else{

                    onResult(false, it.exception?.localizedMessage ?: "Unknown Firestore error")
                }
            }

    }
    fun signup(email: String,name: String, password: String, onResult: (Boolean,String?)->Unit ){

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful){
                    val userId = it.result?.user?.uid

                    val userMode = UserModel(name, email, userId!!)
                    fireStore.collection("users").document(userId)
                        .set(userMode)
                        .addOnCompleteListener {dbTask->
                            if (dbTask.isSuccessful){
                                onResult(true,null)
                            }else{

                                onResult(false,"Something went wrong")
                            }
                        }
                }else{
                    Log.e("FIRESTORE_ERROR", it.exception?.message ?: "Unknown error")
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }
}