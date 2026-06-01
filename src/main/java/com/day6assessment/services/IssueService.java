package com.day6assessment.services;

import java.util.ArrayList;
import java.util.List;

import com.day6assessment.models.Bug;
import com.day6assessment.models.Issue;
import com.day6assessment.exceptions.EmptyTitleException;
import com.day6assessment.exceptions.InvalidSeverityException;

public class IssueService {

    private List<Issue> issues = new ArrayList<Issue>();

    public void addIssue(Issue issue)
            throws InvalidSeverityException, EmptyTitleException {

        if (issue.getTitle() == null ||
                issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException(
                    "Title cannot be empty");
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String sev = bug.getSeverity();

            if (!sev.equalsIgnoreCase("Low") &&
                    !sev.equalsIgnoreCase("Medium") &&
                    !sev.equalsIgnoreCase("High")) {

                throw new InvalidSeverityException(
                        "Invalid severity");
            }
        }

        issues.add(issue);
    }

    public void displayAllIssues() {

        for (Issue issue : issues) {
            issue.displayDetails();
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> result = new ArrayList<Issue>();

        for (Issue issue : issues) {

            if (issue.getType().equalsIgnoreCase(type)) {
                result.add(issue);
            }
        }

        return result;
    }
}