db = db.getSiblingDB("Academia");

db.dropDatabase();

db.alunos.createIndex({ cpf: 1 }, { unique: true });
db.instrutores.createIndex({ cpf: 1 }, { unique: true });
db.instrutores.createIndex({ cref: 1 }, { unique: true });
db.planos.createIndex({ nome_plano: 1 }, { unique: true });
db.matriculas.createIndex({ id_aluno: 1, status: 1 });
db.matriculas.createIndex({ id_plano: 1 });
db.avaliacoes_fisicas.createIndex({ id_aluno: 1, data_avaliacao: 1 });
db.fichas.createIndex({ id_aluno: 1 });


db.alunos.insertMany([
  {
    _id: 1,
    nome: "Lucas Ferreira",
    telefone: "(47) 99123-4567",
    data_nascimento: "1998-05-14",
    email: "lucas.ferreira@email.com",
    cpf: "11122233344",
    endereco: "Rua XV de Novembro, 450 - Centro"
  },
  {
    _id: 2,
    nome: "Mariana Souza",
    telefone: "(47) 99234-5678",
    data_nascimento: "2000-09-22",
    email: "mariana.souza@email.com",
    cpf: "22233344455",
    endereco: "Rua Blumenau, 1200 - América"
  },
  {
    _id: 3,
    nome: "Rafael Oliveira",
    telefone: "(47) 99345-6789",
    data_nascimento: "1995-02-10",
    email: "rafael.oliveira@email.com",
    cpf: "33344455566",
    endereco: "Av. Getúlio Vargas, 890 - Bucarein"
  },
  {
    _id: 4,
    nome: "Beatriz Almeida",
    telefone: "(47) 99456-7890",
    data_nascimento: "2002-11-30",
    email: "beatriz.almeida@email.com",
    cpf: "44455566677",
    endereco: "Rua Dona Francisca, 2100 - Saguaçu"
  },
  {
    _id: 5,
    nome: "Camila Costa",
    telefone: "(47) 99567-8901",
    data_nascimento: "1999-07-08",
    email: "camila.costa@email.com",
    cpf: "55566677788",
    endereco: "Rua Timbó, 315 - América"
  }
]);

db.instrutores.insertMany([
  {
    _id: 1,
    cpf: "66677788899",
    cref: "CREF 012345-G/SC",
    nome: "Carlos Eduardo Mendes",
    telefone: "(47) 98811-2233",
    email: "carlos.mendes@academia.com",
    endereco: "Rua João Colin, 1500 - América",
    especialidade: "Musculação e Hipertrofia"
  },
  {
    _id: 2,
    cpf: "77788899900",
    cref: "CREF 067890-G/SC",
    nome: "Fernanda Rocha",
    telefone: "(47) 98822-3344",
    email: "fernanda.rocha@academia.com",
    endereco: "Rua Max Colin, 780 - Glória",
    especialidade: "Avaliação Física e Funcional"
  },
  {
    _id: 3,
    cpf: "88899900011",
    cref: "CREF 054321-G/SC",
    nome: "Rodrigo Nascimento",
    telefone: "(47) 98833-4455",
    email: "rodrigo.n@academia.com",
    endereco: "Rua Iririú, 920 - Iririú",
    especialidade: "Calistenia e Condicionamento"
  }
]);

db.planos.insertMany([
  {
    _id: 1,
    nome_plano: "Mensal Básico",
    preco: 129.90,
    descricao: "Acesso livre à musculação de segunda a sábado",
    duracao: 30
  },
  {
    _id: 2,
    nome_plano: "Trimestral Plus",
    preco: 349.90,
    descricao: "Musculação, aulas coletivas e 1 avaliação física",
    duracao: 90
  },
  {
    _id: 3,
    nome_plano: "Anual VIP",
    preco: 1199.90,
    descricao: "Acesso irrestrito, avaliações bimestrais e estacionamento",
    duracao: 365
  },
  {
    _id: 4,
    nome_plano: "Day Use",
    preco: 35.00,
    descricao: "Diária avulsa para visitantes (sem adesão ativa para teste de relatório)",
    duracao: 1
  }
]);

db.equipamentos.insertMany([
  { _id: 1, nome: "Banco Supino Reto", marca: "Movement", status: "Disponível" },
  { _id: 2, nome: "Puxador Alto (Pulley)", marca: "Life Fitness", status: "Disponível" },
  { _id: 3, nome: "Leg Press 45°", marca: "Technogym", status: "Disponível" },
  { _id: 4, nome: "Cadeira Extensora", marca: "Movement", status: "Em Manutenção" },
  { _id: 5, nome: "Crossover Polia Dupla", marca: "Life Fitness", status: "Disponível" }
]);

db.exercicios.insertMany([
  { _id: 1, nome_exercicio: "Supino Reto com Barra", grupo_muscular: "Peitoral", id_equipamento: 1 },
  { _id: 2, nome_exercicio: "Puxada Frontal Aberta", grupo_muscular: "Dorsal", id_equipamento: 2 },
  { _id: 3, nome_exercicio: "Leg Press 45 Graus", grupo_muscular: "Quadríceps", id_equipamento: 3 },
  { _id: 4, nome_exercicio: "Tríceps Corda na Polia", grupo_muscular: "Tríceps", id_equipamento: 5 },
  { _id: 5, nome_exercicio: "Flexão de Braço", grupo_muscular: "Peitoral", id_equipamento: null },
  { _id: 6, nome_exercicio: "Abdominal Supra no Solo", grupo_muscular: "Abdômen", id_equipamento: null }
]);

db.matriculas.insertMany([
  { _id: 1, id_aluno: 1, id_plano: 3, data_inicio: "2026-01-10", data_vencimento: "2027-01-10", status: "Ativa" },
  { _id: 2, id_aluno: 2, id_plano: 2, data_inicio: "2026-09-15", data_vencimento: "2026-12-14", status: "Ativa" },
  { _id: 3, id_aluno: 3, id_plano: 1, data_inicio: "2026-11-05", data_vencimento: "2026-12-05", status: "Ativa" },
  { _id: 4, id_aluno: 4, id_plano: 1, data_inicio: "2026-11-10", data_vencimento: "2026-12-10", status: "Ativa" },
  { _id: 5, id_aluno: 5, id_plano: 1, data_inicio: "2026-08-01", data_vencimento: "2026-08-31", status: "Cancelada" }
]);

db.avaliacoes_fisicas.insertMany([
  {
    _id: 1,
    id_aluno: 1,
    id_instrutor: 2,
    data_avaliacao: "2026-02-01",
    peso: 86.5,
    altura: 1.78,
    percentual_gordura: 22.4,
    observacoes: "Avaliação inicial - foco em redução de gordura"
  },
  {
    _id: 2,
    id_aluno: 1,
    id_instrutor: 2,
    data_avaliacao: "2026-06-01",
    peso: 81.2,
    altura: 1.78,
    percentual_gordura: 18.1,
    observacoes: "Boa resposta ao déficit calórico e treino ABC"
  },
  {
    _id: 3,
    id_aluno: 1,
    id_instrutor: 2,
    data_avaliacao: "2026-10-01",
    peso: 78.4,
    altura: 1.78,
    percentual_gordura: 14.8,
    observacoes: "Meta atingida - iniciar fase de hipertrofia"
  },
  {
    _id: 4,
    id_aluno: 2,
    id_instrutor: 1,
    data_avaliacao: "2026-09-20",
    peso: 62.0,
    altura: 1.65,
    percentual_gordura: 21.0,
    observacoes: "Condicionamento geral e fortalecimento de membros inferiores"
  }
]);

db.fichas.insertMany([
  {
    _id: 1,
    id_aluno: 1,
    id_instrutor: 1,
    data_inicio: "2026-10-05",
    data_fim: "2027-01-05",
    objetivo: "Hipertrofia Avançada (Divisão AB)",
    itens_treino: [
      { divisao_treino: "Treino A (Peito/Tríceps)", id_exercicio: 1, series: 4, repeticoes: 10, carga: 40.0 },
      { divisao_treino: "Treino A (Peito/Tríceps)", id_exercicio: 4, series: 3, repeticoes: 12, carga: 25.0 },
      { divisao_treino: "Treino A (Peito/Tríceps)", id_exercicio: 5, series: 3, repeticoes: 15, carga: null },
      { divisao_treino: "Treino B (Costas/Pernas)", id_exercicio: 2, series: 4, repeticoes: 10, carga: 45.0 },
      { divisao_treino: "Treino B (Costas/Pernas)", id_exercicio: 3, series: 4, repeticoes: 12, carga: 120.0 }
    ]
  },
  {
    _id: 2,
    id_aluno: 2,
    id_instrutor: 3,
    data_inicio: "2026-09-22",
    data_fim: "2026-12-22",
    objetivo: "Resistência Muscular e Core",
    itens_treino: [
      { divisao_treino: "Treino A (Full Body)", id_exercicio: 3, series: 3, repeticoes: 15, carga: 80.0 },
      { divisao_treino: "Treino A (Full Body)", id_exercicio: 6, series: 4, repeticoes: 20, carga: null }
    ]
  }
]);

db.counters.insertMany([
  { _id: "alunos", seq: 5 },
  { _id: "instrutores", seq: 3 },
  { _id: "planos", seq: 4 },
  { _id: "equipamentos", seq: 5 },
  { _id: "exercicios", seq: 6 },
  { _id: "matriculas", seq: 5 },
  { _id: "avaliacoes_fisicas", seq: 4 },
  { _id: "fichas", seq: 2 }
]);