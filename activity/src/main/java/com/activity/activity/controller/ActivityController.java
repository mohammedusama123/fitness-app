package com.activity.activity.controller;

import com.activity.activity.dto.ActivityRequest;
import com.activity.activity.dto.ActivityResponse;
import com.activity.activity.entity.Activity;
import com.activity.activity.service.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody @Valid ActivityRequest request,
                                                          @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getSubject();
        request.setUserId(userId);
        ActivityResponse response = activityService.trackActivity(request);
        URI location = URI.create("/api/activities/" + response.getId());
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/user")
    public ResponseEntity<List<ActivityResponse>> findByUserId(@RequestHeader("X-User-Id") String userId) {
        return ResponseEntity.ok(activityService.findByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivityResponse> findById(@PathVariable String id) {
        return ResponseEntity.ok(activityService.findById(id));
    }
}
