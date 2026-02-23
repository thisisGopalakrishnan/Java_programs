Feature: Login Feature

Background:
Given excecuting background

@check
  Scenario Outline: Login with multiple users
    Given I login with username "<username>" and password "<password>"
    When  testing
    Then  closing the browser

    Examples:
      | username | password |
      | Admin    | admin@123    |
    
 @second  
 Scenario: testing
 Given  Hello

