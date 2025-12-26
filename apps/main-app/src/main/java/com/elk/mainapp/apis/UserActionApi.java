package com.elk.mainapp.apis;

import com.elk.mainapp.domain.UserAction;
import com.elk.mainapp.service.UserActionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserActionApi {
    private final UserActionService userActionService;

    @GetMapping("/user-actions/random-action")
    public String randomAction() {
        log.info("Request for a Random Action");
        return userActionService.randomAction();
    }

    @GetMapping("/user-actions/random-error")
    @ResponseStatus(HttpStatus.OK)
    public void randomError() {
        log.info("Request for a Random Error");
        userActionService.randomError();
    }

    @GetMapping("/user-actions/random-call")
    public String randomCallToOtherService() {
        log.info("Request for a Random call to Other Service");
        return userActionService.randomCall();
    }

    @GetMapping("/user-actions")
    public List<UserAction> getAllActions(@ParameterObject Pageable pageable) {
        return userActionService.getAllActions(pageable);
    }
}
