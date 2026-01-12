Feature: This feature is to test ANZ_PAP application

  @scenario1 @Test_Case_1_4
  Scenario: This scenario is to login to an application
    Given User is in LoginPage
    When User enters username and password
    And clicks on Login
    Then user should be navigated inside ANZ_PAP application
    And Logo should be displayed correctly

  @scenario2 @Test_Case_2_3
  Scenario: Verify all the user are able to  access AZ Company Portal through Sales force

    Given User is in LoginPage
    When i Logged into PAP Application using BA as a user
    And I navigate to login to with the Henry Williams user
    Then all the users should be navigated inside AZ Company Portal
