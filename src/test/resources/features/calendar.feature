Feature: Teste exploratório calendário Iterasys

  Scenario: Fluxo completo de login e manipulação do calendário

    Given que acesso a plataforma "https://iterasys.com/"
    When clico no botão Acessar
    And informo o usuario "E-MAIL"
    And informo a senha "SENHA"
    And clico no botão de login
    Then devo visualizar o texto "Linha do tempo"
    When acesso o menu do usuario
    And clico na opcao Calendario
    Then devo visualizar o titulo "Calendário"
    When clico no botao proximo mes
    And clico em Novo evento
    And preencho o titulo com "FTS 13"
    And clico em Salvar evento
    Then devo visualizar o evento "FTS 13"
    When clico para editar o evento "FTS 13"
    And altero o titulo para "FTS 138"
    And salvo a edicao
    Then devo visualizar o evento "FTS 138"
    When aplico o filtro Mes
    And aplico o filtro Dia
    And aplico o filtro Proximos eventos
