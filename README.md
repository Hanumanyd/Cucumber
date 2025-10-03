# cucumber: It is a testing framework with BDD Approach with gherkin
# Language i:e plain english text language basically for nontechnical bussiness stakeholder it is basically used by service based company
# 1)feature file:here the first statement is start from feature keyword
# with different scenario which having Given when then with and then which used when then having multiple statement
# Scenario outline: It is used when there is data required multiple dataset in same Scenario
# 2)step definition:here the given when then are mapped in method form and logic are written to execute
# 3)RunnerClass:it is basically used to sync feature and step definition using @cucumber annotation,@tagging like smoke ,sanity,regression etc
# 4) Data tables : it is used for large dataset like list map
# 5) report ---cucumber report
# 6) run through command line
# 7)Background keyword is used for common things for all Scenario
# 8)@tag and or ,and not.
# 9)Hooks 1)scenario hooks ---@before--executed before each scenario
#  ------@After--executed before each scenario
# 2)step hook ---@beforestep---executed before each steps (i:e from GWT steps)
#  ----@Afterstep  executed after each steps
# 3)conditional hook-----@before("@sanity")
# http://localhost:8081/login ---for jenkins
# mvn test -DCucumber.options="Feature file path" ---specific feature
# mvn test -DCucumber.options="Feature file path:4" ---specific scenario
# mvn test -DCucumber.options="--tags @smoke" ---run with tags
# mvn test -DCucumber.options="--plugin html:target/HtmlReports" ---report run

# In a feature there is maximum limit 11 with 3 to 4 scenario line  ---good practice

