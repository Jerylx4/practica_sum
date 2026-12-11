package ec.edu.uce.academico.domain.infrastructure.persistence.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Collectors;

import ec.edu.uce.academico.domain.model.Auditoria;
import ec.edu.uce.academico.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@AuditoriaOp
public class AuditoriaInterceptor {
    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptor(InvocationContext ctx) throws Exception{
        LocalDateTime fechaEjecucion = LocalDateTime.now();

        Long inicio = System.currentTimeMillis();
        Object resultado = ctx.proceed();
        Long fin = System.currentTimeMillis() - inicio;

        Object[] params = ctx.getParameters();

        String argumentos = Arrays.stream(params).map(arg -> arg.toString()).collect(Collectors.joining(" | "));

        Auditoria a = new Auditoria();
        a.setNombreMetodo(ctx.getMethod().getName());
        a.setArgumento(argumentos);
        a.setFechaHoraEjecucion(fechaEjecucion);
        a.setTiempoEjecucionMs(fin);
        
        this.auditoriaRepository.create(a);

        System.out.println("Auditoria registrada [metodo: " + a.getNombreMetodo() + " | tiempo: " + a.getTiempoEjecucionMs() + " ms");
        return resultado;
    }
}
