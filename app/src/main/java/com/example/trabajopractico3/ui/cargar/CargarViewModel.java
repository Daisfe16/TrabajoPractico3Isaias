package com.example.trabajopractico3.ui.cargar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import static com.example.trabajopractico3.MainActivity.stock;

import com.example.trabajopractico3.modal.Producto;

import java.util.ArrayList;

public class CargarViewModel extends ViewModel {

    private MutableLiveData<ArrayList<Producto>> mLista;
    private MutableLiveData<String> eventoError = new MutableLiveData<>();

    public LiveData<ArrayList<Producto>> getMLista() {
        if (mLista == null) {
            mLista = new MutableLiveData<>();
        }
        return mLista;
    }

    public LiveData<String> getEventoError() {
        return eventoError;
    }

    public void cargarLista() {
        if (mLista != null)
            mLista.setValue(stock);
    }

    public void agregarProducto(String codigo, String descripcion, double precio) {


        if (codigo.isEmpty() || descripcion.isEmpty()) {
            eventoError.setValue("Completar todos los campos");
            return;
        }


        for (Producto p : stock) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                eventoError.setValue("Ya existe un producto con ese código");
                return;
            }
        }


        Producto nuevo = new Producto(codigo, descripcion, precio);
        stock.add(nuevo);


        if (mLista != null) mLista.setValue(stock);
    }
}
