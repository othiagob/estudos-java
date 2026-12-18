# Metodologia de estudo

Esta base não é um resumo de vídeos. Ela foi desenhada a partir do que a ciência da aprendizagem sabe sobre **reter** conhecimento — porque o objetivo não é "já vi esse conteúdo", e sim conseguir usar Java meses depois, numa entrevista, num projeto ou estudando Spring.

## O que a evidência diz

Uma das revisões mais citadas da área, Dunlosky et al. (2013), avaliou dez técnicas de estudo. Duas receberam a classificação mais alta de utilidade:

- **Teste prático / recuperação ativa** (*practice testing*): tentar lembrar e produzir a resposta **antes** de consultar o material. Em programação, isso significa escrever o código do zero, prever a saída de um trecho, responder perguntas sem olhar.
- **Prática distribuída** (*distributed practice*): espalhar o estudo e as revisões ao longo do tempo, em vez de concentrar tudo numa sessão só.

Técnicas como reler, grifar e resumir passivamente tiveram utilidade baixa. Ou seja: **reassistir à aula dá sensação de aprendizado, mas fixa pouco**. O que fixa é tentar, errar, corrigir e revisar depois.

Além dessas duas, esta metodologia usa três apoios práticos:

- **Autoexplicação (técnica de Feynman):** explicar o conceito em voz alta, com suas palavras, como se ensinasse alguém. Onde a explicação trava, está a lacuna.
- **Exemplos trabalhados com retirada gradual de apoio:** primeiro estudar um exemplo resolvido e comentado, depois completar lacunas, depois resolver do zero. Isso evita o salto brusco da teoria para a folha em branco.
- **Prática deliberada nos pontos fracos:** os exercícios miram os erros que você realmente comete (registrados no diário de erros), não só o que já é confortável.

## O ciclo de cada tópico

Todo tópico desta base segue o mesmo ciclo de 7 passos:

| Passo | O que fazer | Tempo sugerido |
|---|---|---|
| 1. **Prévia** | Ler os objetivos do tópico e tentar responder às perguntas iniciais sem estudar | 5 min |
| 2. **Teoria guiada** | Ler a teoria do tópico e/ou assistir às aulas indicadas do DevDojo, pausando para prever o que vem a seguir | 20–40 min |
| 3. **Exemplo trabalhado** | Rodar o exemplo comentado, mudar valores e prever o resultado antes de executar | 10 min |
| 4. **Reconstrução** | Fechar o material e reescrever o exemplo do zero. Travou? Consulte só a linha necessária e anote a lacuna | 10–15 min |
| 5. **Exercícios** | Resolver os exercícios do tópico, do guiado ao desafio, sem consultar a solução antes de tentar de verdade | 20–40 min |
| 6. **Explicação** | Explicar o tópico em voz alta (ou por escrito no `PROGRESSO.md`) como se ensinasse alguém | 5 min |
| 7. **Revisão espaçada** | Revisar em D+1, D+3, D+7, D+14 e D+30 com perguntas e um exercício curto de recuperação | 5–10 min cada |

Uma sessão de estudo de **60 a 90 minutos** cobre um tópico pequeno ou metade de um tópico grande. Sessões curtas e frequentes valem mais que maratonas raras — é a prática distribuída em ação.

## Critério de conclusão de um tópico

Um tópico só é marcado como concluído quando você consegue, **sem consultar o material**:

- [ ] Explicar o conceito com suas palavras e dizer **quando** ele é usado (e quando não é);
- [ ] Escrever um exemplo funcional do zero;
- [ ] Resolver os exercícios do tópico, incluindo o desafio;
- [ ] Acertar as perguntas de revisão de D+7.

Se algum item falhar, não é fracasso: é o sistema funcionando. Volte ao passo correspondente, registre o erro e revise de novo.

## Como o tutor trabalha com você

- **Não entrega a solução pronta** antes da sua tentativa. Primeiro vêm perguntas e dicas progressivas; a resposta completa só depois do esforço — é a recuperação ativa funcionando.
- **Corrige o raciocínio, não só o código:** importa entender *por que* algo funciona.
- **Gera o próximo tópico** apenas quando o atual é concluído, já conectado aos seus erros e dúvidas reais.
- **Cobra as revisões espaçadas** e mistura exercícios de tópicos antigos com os novos (intercalação), para você aprender a *escolher* a ferramenta certa, não só executar a que foi pedida.

## Diário de erros

Todo erro que se repete vai para o `PROGRESSO.md`, com três informações: o que aconteceu, por que aconteceu e como reconhecer da próxima vez. Erro registrado vira exercício futuro; erro esquecido vira erro repetido.

## Fontes desta metodologia

- Dunlosky, J. et al. (2013). *Improving Students' Learning With Effective Learning Techniques.* Psychological Science in the Public Interest, 14(1), 4–58. — prática de teste e prática distribuída com maior utilidade; reler e grifar com baixa utilidade.
- Cepeda, N. J. et al. (2006). *Distributed Practice in Verbal Recall Tasks: A Review and Quantitative Synthesis.* Psychological Bulletin, 132(3), 354–380. — meta-análise do efeito do espaçamento.
- Roediger, H. L. & Karpicke, J. D. (2006). *Test-Enhanced Learning.* Psychological Science, 17(3), 249–255. — testar-se fixa mais que reestudar.
