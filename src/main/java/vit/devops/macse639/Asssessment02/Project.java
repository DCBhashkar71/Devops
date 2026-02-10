package vit.devops.macse639.Asssessment02;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Project extends CEO {

    private static final Logger logger =
            LogManager.getLogger(Project.class);

    private int id;
    private int taskId;
    private int access;
    private String name;

    public void addProject() {
        logger.info("Project added using log4j by 25MCS0014");
        System.out.println("Project added successfully by 25MCS0014");
    }
}
