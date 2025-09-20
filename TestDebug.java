import com.exemplo.taskmanager.launcher.config.DependencyInjection;

public class TestDebug {
    public static void main(String[] args) {
        try {
            System.out.println("Testando DependencyInjection...");
            DependencyInjection di = DependencyInjection.getInstance();
            System.out.println("DI criado com sucesso");
            
            var controller = di.getTaskController();
            System.out.println("Controller obtido: " + controller);
            
            String result = controller.createTask("{\"title\":\"teste\",\"description\":\"teste\"}");
            System.out.println("Resultado: " + result);
            
        } catch (Exception e) {
            System.out.println("Erro encontrado: " + e.getClass().getSimpleName());
            System.out.println("Mensagem: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
