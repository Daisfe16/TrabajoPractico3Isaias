package com.example.trabajopractico3.ui.listar;

import static com.example.trabajopractico3.MainActivity.stock;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico3.modal.Producto;

public class ListarViewModel extends ViewModel {

    private MutableLiveData<String> mError, mCorrecto;

    public LiveData<String> getMError() {
        if (mError == null) mError = new MutableLiveData<>();
        return mError;
    }

    public LiveData<String> getMCorrecto() {
        if (mCorrecto == null) mCorrecto = new MutableLiveData<>();
        return mCorrecto;
    }

    public void validar(String codigo, String descripcion, String precio) {
        if (codigo.isEmpty() || descripcion.isEmpty() || precio.isEmpty()) {
            mError.setValue("Por favor, complete toda la información.");
            return;
        }

        double precioNum;
        try {
            precioNum = Double.parseDouble(precio);
        } catch (NumberFormatException e) {
            mError.setValue("Ingrese un precio válido.");
            return;
        }

        if (precioNum <= 0) {
            mError.setValue("El precio no puede ser cero o negativo.");
            return;
        }


        for (Producto p : stock) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                mError.setValue("El código ingresado ya está registrado.");
                return;
            }
            if (p.getDescripcion().equalsIgnoreCase(descripcion)) {
                mError.setValue("El producto ingresado ya existe.");
                return;
            }
        }


        Producto producto = new Producto(codigo, descripcion, precioNum);
        stock.add(producto);
        mCorrecto.setValue("¡Producto agregado correctamente!");

    }
}
