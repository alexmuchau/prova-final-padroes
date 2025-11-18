# Descritivo

Um sistema antifraude para pagamentos online realiza uma cadeia de verificações antes de aprovar uma transação. Entre as verificações estão: análise de valor suspeito, análise de geolocalização, verificação de histórico do usuário e detecção de dispositivo incomum. Novos tipos de verificações devem poder ser adicionados futuramente sem modificar as verificações já existentes. A transação deve passar pela cadeia e ser barrada imediatamente ao falhar em qualquer etapa.

Implemente uma solução em Java que modele essa cadeia de verificações de forma flexível, permitindo criar, reorganizar ou estender a cadeia de validações sem alterar as etapas já implementadas.