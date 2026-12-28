package com.tolli.bookmark;

import java.io.Serializable;

public record BookmarkId(String user, Integer verse) implements Serializable {
}
