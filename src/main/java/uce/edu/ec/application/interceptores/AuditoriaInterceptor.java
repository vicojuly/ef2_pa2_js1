package uce.edu.ec.application.interceptores;

import java.util.Arrays;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.services.AuditoriaService;
import uce.edu.ec.application.services.VehiculoService;
import uce.edu.ec.domain.model.Auditoria;

@Auditar
@Transactional
public class AuditoriaInterceptor {
    
    @Inject
    AuditoriaService auditoriaService;

    @Inject
    VehiculoService vehiculoService;

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception{

        Auditoria auditoria = new Auditoria();
        Integer guardarContar = 0;
        Integer eliminarContar = 0;
        Integer actualizarPorPlacaContar = 0;
        Integer buscarPorPlaca = 0;

        Object resultado = context.proceed();

        String nombreMetodo = context.getMethod().getName();
        
        if(nombreMetodo.equals("guardar")){
            ++guardarContar;
        }if(nombreMetodo.equals("eliminar")){
            ++eliminarContar;
        }if(nombreMetodo.equals("actualizarPorPlaca")){
            ++actualizarPorPlacaContar;
        }if(nombreMetodo.equals("buscarPorPlaca")){
            ++buscarPorPlaca;
        }

        Object[] argumentos = context.getParameters();
        String texto = Arrays.toString(argumentos);
        System.out.println("Argumentos: " + texto);

        auditoria.setInsert(guardarContar);
        auditoria.setDelete(eliminarContar);
        auditoria.setSelect(buscarPorPlaca);
        auditoria.setUpdate(actualizarPorPlacaContar);
        
        return resultado;
    }

}
