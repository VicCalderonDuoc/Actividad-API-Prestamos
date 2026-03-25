package main.java.com.example.Prestamos.service;

import com.example.Prestamos.model.Prestamo;
import com.example.Prestamos.repository.PrestamosRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {

    private final PrestamosRepository prestamosrepository;

    public PrestamoService(PrestamoService prestamoService) {
        this.prestamosrepository = prestamosrepository;
    }

    public Prestamo guardarPrestamo(Prestamo prestamo) {
        return prestamosrepository.save(prestamo);

    if (codigoLibro == null) {
        System.out.println("Error, el codigo del libro no puede estar vacio");
    }else{
        this.codigoLibro = codigoLibro;
        p1=1;
    }

    if (diasPrestamo > 30) {
        System.out.println("Error, el plazo de prestamo excede el limite de 30 dias");
    }else{
        this.diasPrestamo = diasPrestamo;
        p2=1;
    }
    
    if (rutUsuario.lenght() < 8) {
        System.out.println("Error, el rut ingresado es invalido");
    }else{
        this.rutUsuario = rutUsuario;
        p3=1;
    }

    if (p1==1 || p2==1 || p3==1){
        this.fechaInicio = LocalDate.now();
        System.out.println("Inicio del prestamo: " + LocalDate.now());
    }else{
        System.out.println("Error, uno de los campos requerido no es valido");
}
}
}


    
