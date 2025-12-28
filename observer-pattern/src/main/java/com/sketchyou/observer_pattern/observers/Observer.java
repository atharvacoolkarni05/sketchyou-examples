package com.sketchyou.observer_pattern.observers;

import com.sketchyou.observer_pattern.subject.Subject;

public interface Observer<T> {
    // The subject passes itself so the observer can "pull" the data
    void update(Subject<T> subject);
}