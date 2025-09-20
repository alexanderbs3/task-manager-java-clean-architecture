# Contribuindo para o Task Manager

Obrigado pelo seu interesse em contribuir! 🎉

## Como Contribuir

### 1. Fork do Projeto
- Faça um fork deste repositório
- Clone o fork para sua máquina local

### 2. Configurar o Ambiente
```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/task-manager.git
cd task-manager

# Compilar e testar
mvn clean compile
mvn test
```

### 3. Fazer Alterações
- Crie uma branch para sua feature: `git checkout -b feature/nova-funcionalidade`
- Faça suas alterações seguindo as convenções do projeto
- Adicione testes para novas funcionalidades
- Execute os testes: `mvn test`

### 4. Commit e Push
- Commit com mensagens descritivas
- Push para sua branch: `git push origin feature/nova-funcionalidade`

### 5. Pull Request
- Abra um Pull Request descrevendo suas alterações
- Aguarde o review

## Padrões de Código

### Java
- Use Java 21+ features quando apropriado
- Siga as convenções de nomenclatura Java
- Mantenha métodos pequenos e focados
- Adicione JavaDoc para APIs públicas

### Testes
- Escreva testes para toda nova funcionalidade
- Use nomes descritivos para testes
- Siga o padrão AAA (Arrange, Act, Assert)
- Mantenha cobertura de testes alta

### Commits
Use conventional commits:
- `feat:` para novas funcionalidades
- `fix:` para correções de bugs  
- `docs:` para documentação
- `test:` para testes
- `refactor:` para refatoração

## Arquitetura

Este projeto segue Clean Architecture:
- **Domain**: Regras de negócio puras
- **Application**: Casos de uso
- **Infrastructure**: Implementações técnicas
- **API**: Controllers e interfaces

Respeite as dependências: Domain ← Application ← Infrastructure/API
