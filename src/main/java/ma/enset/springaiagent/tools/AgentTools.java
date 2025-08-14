package ma.enset.springaiagent.tools;


import lombok.experimental.Tolerate;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class AgentTools {

    @Tool(description = "Get info about en employee")
  public EmployeeInfo getEmployeeInfo(@ToolParam(description = "Employee Name") String employeeName) {
       return  new EmployeeInfo(
               employeeName,50000,30
       );
  }
}

record  EmployeeInfo (
        String name
        , double salary
        , int seniority )
{

}