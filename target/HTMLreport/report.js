$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("src/test/resources/Feature/login.feature");
formatter.feature({
  "name": "Validate the Login Functionality",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "Validate the login with Invalid credentials",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Smoke"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User enters invalid username and password",
  "keyword": "When "
});
formatter.match({
  "location": "LoginStepDefintion.userEntersInvalidUsernameAndPassword()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.match({
  "location": "LoginStepDefintion.user_clicks_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Users should see the error message",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefintion.users_should_see_the_error_message()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "Validate the login with valid credentials",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Smoke"
    },
    {
      "name": "@Regression"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User enters  valid username and password",
  "rows": [
    {
      "cells": [
        "username",
        "password"
      ]
    },
    {
      "cells": [
        "lenin",
        "123324"
      ]
    },
    {
      "cells": [
        "jamal",
        "424234"
      ]
    },
    {
      "cells": [
        "kalith",
        "34535"
      ]
    },
    {
      "cells": [
        "jegan",
        "344"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({
  "location": "LoginStepDefintion.userEntersValidUsernameAndPassword(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.match({
  "location": "LoginStepDefintion.user_clicks_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Users should redirect to the page",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefintion.usersShouldRedirectToThePage()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenarioOutline({
  "name": "Validate the login with dynamic credentials",
  "description": "",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Sanity"
    }
  ]
});
formatter.step({
  "name": "User enters invalid \"\u003cusername\u003e\" and \"\u003cpassword\u003e\"",
  "keyword": "When "
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.step({
  "name": "Users should see the error message",
  "keyword": "Then "
});
formatter.examples({
  "name": "",
  "description": "",
  "keyword": "Examples",
  "rows": [
    {
      "cells": [
        "username",
        "password"
      ]
    },
    {
      "cells": [
        "lenin",
        "2334"
      ]
    },
    {
      "cells": [
        "arief",
        "234234"
      ]
    },
    {
      "cells": [
        "jamal",
        "567567"
      ]
    }
  ]
});
formatter.scenario({
  "name": "Validate the login with dynamic credentials",
  "description": "",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Sanity"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User enters invalid \"lenin\" and \"2334\"",
  "keyword": "When "
});
formatter.match({
  "location": "LoginStepDefintion.userEntersInvalidAnd(String,String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.match({
  "location": "LoginStepDefintion.user_clicks_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Users should see the error message",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefintion.users_should_see_the_error_message()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "Validate the login with dynamic credentials",
  "description": "",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Sanity"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User enters invalid \"arief\" and \"234234\"",
  "keyword": "When "
});
formatter.match({
  "location": "LoginStepDefintion.userEntersInvalidAnd(String,String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.match({
  "location": "LoginStepDefintion.user_clicks_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Users should see the error message",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefintion.users_should_see_the_error_message()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "Validate the login with dynamic credentials",
  "description": "",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Sanity"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User enters invalid \"jamal\" and \"567567\"",
  "keyword": "When "
});
formatter.match({
  "location": "LoginStepDefintion.userEntersInvalidAnd(String,String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on login button",
  "keyword": "And "
});
formatter.match({
  "location": "LoginStepDefintion.user_clicks_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Users should see the error message",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefintion.users_should_see_the_error_message()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
});