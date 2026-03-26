Feature: Practice Programs

  Scenario: Finding the Palindrome word in a Sentence
    Given Finding the Palindrome word in a Sentence

  Scenario Outline: Find the count of the Palindrome words in a Sentence
    Given Find the count of the Palindrome words in a "<Sentence>"
    Examples:
      | Sentence                                                             |
      | abcdedcba Wow this is a wow level hhhhhhhhhhhhhhhhh test mom masdsam |
      |                                                                      |
      | Wow! This is level@ test$                                            |

  Scenario Outline: Find the count of the unique Palindrome words in a Sentence
    Given Find the count of the unique Palindrome words in a "<Sentence>"
    Examples:
      | Sentence                     |
      | madam level madam noon level |