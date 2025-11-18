# Descritivo

Um sistema corporativo centraliza todos os logs de execução (erros, eventos e auditoria) em um único componente responsável por registrar informações em arquivo e enviá-las para um servidor externo de monitoramento. Esse componente deve existir em apenas uma instância em toda a aplicação, garantindo acesso global e prevenção de inconsistências decorrentes de múltiplas instâncias simultâneas.

Implemente uma solução em Java que assegure que o módulo de logging seja criado apenas uma vez e forneça um ponto de acesso global seguro à instância, incluindo tratamento adequado para ambientes multi-thread.