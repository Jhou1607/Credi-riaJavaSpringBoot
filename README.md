# 🛍️ TechStore - Sistema de Gerenciamento de Produtos de Tecnologia

Este projeto foi personalizado a partir de um sistema de cadastro de usuários para um **Sistema de Gerenciamento de Produtos de Tecnologia** completo e moderno.

## 🚀 Funcionalidades

### 🎯 **Interface Moderna**
- ✅ **Design Responsivo**: Interface adaptável para desktop, tablet e mobile
- 🎨 **Animações Suaves**: Transições e efeitos visuais modernos
- 🎭 **Tema Tecnologia**: Focado em produtos de tecnologia
- 📱 **UX Intuitiva**: Interface limpa e fácil de usar

### 🛠️ **Funcionalidades do Sistema**
- ✅ **Adicionar Produtos**: Cadastro com categorias específicas de tecnologia
- 📋 **Lista de Produtos**: Tabela com todos os produtos cadastrados
- 🔍 **Filtro Inteligente**: Busca em tempo real por nome, categoria ou descrição
- ✏️ **Edição com Modal**: Popup com dados pré-carregados para edição
- 🗑️ **Exclusão Direta**: Botão de excluir na própria tabela
- 🔔 **Notificações**: Sistema de toast para feedback visual
- 🔄 **Atualização Automática**: Lista se atualiza após operações

### 📱 **Categorias de Produtos**
- 📱 **Smartphone**: Celulares e smartphones
- 🎧 **Fone de Ouvido**: Fones e headphones
- 🔌 **Carregador**: Carregadores e adaptadores
- 🔋 **Bateria**: Baterias e power banks
- 🔌 **Cabo**: Cabos USB, Lightning, etc.
- 📱 **Case**: Capas e cases para dispositivos
- 🛡️ **Película**: Películas protetoras
- ⚡ **Acessório**: Outros acessórios de tecnologia

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **H2 Database** (banco em memória)
- **Lombok** (para redução de boilerplate)

### Frontend
- **HTML5**
- **CSS3** com design moderno e responsivo
- **JavaScript** (Vanilla JS)
- **Interface responsiva** com gradientes e animações

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/example/cadastro_usuario/
│   │   ├── business/
│   │   │   └── ProdutoService.java          # Lógica de negócio
│   │   ├── controller/
│   │   │   └── ProdutoController.java       # Endpoints REST
│   │   ├── infrastructure/
│   │   │   ├── entitys/
│   │   │   │   └── Produto.java             # Entidade JPA
│   │   │   └── repository/
│   │   │       └── ProdutoRepository.java   # Repositório de dados
│   │   └── CadastroUsuarioApplication.java  # Classe principal
│   └── resources/
│       ├── static/
│       │   ├── index.html                   # Interface web
│       │   └── style.css                    # Estilos personalizados
│       └── application.properties           # Configurações
```

## 🎨 Interface Personalizada

A interface foi completamente redesenhada com:
- **Tema moderno** com gradientes e efeitos visuais
- **Emojis** para melhor experiência do usuário
- **Animações suaves** e transições
- **Design responsivo** para diferentes tamanhos de tela
- **Feedback visual** para todas as operações

## 🚀 Como Executar

1. **Pré-requisitos**:
   - Java 17 ou superior
   - Maven (ou use o wrapper incluído)

2. **Executar o projeto**:
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Acessar a aplicação**:
   - Interface web: http://localhost:8081
   - Console H2: http://localhost:8081/h2-console

## 📊 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/produto` | Criar novo produto |
| GET | `/produto?nome={nome}` | Buscar produto por nome |
| DELETE | `/produto?nome={nome}` | Remover produto por nome |
| PUT | `/produto?id={id}` | Atualizar produto por ID |

## 🗄️ Modelo de Dados

### Entidade Produto
```java
- id: Integer (PK, auto-incremento)
- nome: String (único)
- descricao: String
- preco: BigDecimal
- categoria: String
```

## 🎯 Principais Mudanças Realizadas

1. **Backend**:
   - Renomeação de `Usuario` para `Produto`
   - Adição de campos: descrição, preço, categoria
   - Atualização de todos os serviços e repositórios
   - Mudança de endpoint de `/usuario` para `/produto`

2. **Frontend**:
   - Interface completamente redesenhada
   - Tema de produtos com emojis e cores modernas
   - Formulários adaptados para campos de produto
   - CSS responsivo com gradientes e animações

3. **Configurações**:
   - Nome da aplicação alterado para "gerenciamento-produtos"
   - Porta padrão configurada para 8080
   - Versão Java ajustada para 17

## 🎨 Screenshots da Interface

A interface apresenta:
- **Cabeçalho** com título estilizado e emojis
- **Seções organizadas** para cada operação
- **Campos de entrada** com placeholders descritivos
- **Botões coloridos** com efeitos hover
- **Área de resultado** para exibição de dados
- **Design responsivo** que se adapta a diferentes telas

## 📝 Exemplo de Uso

1. **Adicionar Produto**:
   - Nome: "Smartphone Samsung"
   - Descrição: "Smartphone com 128GB de armazenamento"
   - Preço: 1299.99
   - Categoria: "Eletrônicos"

2. **Buscar Produto**:
   - Digite o nome do produto
   - Clique em "Buscar"
   - Visualize os dados retornados

3. **Atualizar Produto**:
   - Informe o ID do produto
   - Preencha os novos dados
   - Clique em "Atualizar"

---

**Desenvolvido com ❤️ para demonstração de personalização de sistemas Spring Boot**
