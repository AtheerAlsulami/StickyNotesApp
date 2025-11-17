package com.stickynotes.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages all sticky notes.
 * Singleton and Observable.
 */
public class NotesManager {
    private static NotesManager instance;

    private final List<StickyNote> notes;
    private final List<NotesObserver> observers;

    private NotesManager() {
        notes = new ArrayList<>();
        observers = new ArrayList<>();
    }

    /** Returns the singleton instance */
    public static NotesManager getInstance() {
        if (instance == null) {
            instance = new NotesManager();
        }
        return instance;
    }

    /** Adds an observer */
    public void addObserver(NotesObserver observer) {
        observers.add(observer);
    }

    /** Removes an observer */
    public void removeObserver(NotesObserver observer) {
        observers.remove(observer);
    }

    /** Notifies all observers */
    private void notifyObservers() {
        for (NotesObserver observer : observers) {
            observer.update();
        }
    }

    /** @return unmodifiable list of notes */
    public List<StickyNote> getNotes() {
        return Collections.unmodifiableList(notes);
    }

    /** Adds a new note */
    public void addNote(StickyNote note) {
        notes.add(note);
        notifyObservers();
    }

    /** Removes a note */
    public void removeNote(StickyNote note) {
        notes.remove(note);
        notifyObservers();
    }

    /** Updates a note */
    public void updateNote(StickyNote oldNote, StickyNote newNote) {
        int index = notes.indexOf(oldNote);
        if (index != -1) {
            notes.set(index, newNote);
            notifyObservers();
        }
    }
}

