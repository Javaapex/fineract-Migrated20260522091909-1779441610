```java
package com.acme.fineract.portfolio.note.service;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.acme.fineract.portfolio.note.data.NoteData;
import org.apache.fineract.portfolio.note.service.NoteReadPlatformService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.InitializingBean;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AcmeNoteReadPlatformServiceTest {

    @Mock
    private InitializingBean initializingBean;

    @InjectMocks
    private AcmeNoteReadPlatformService acmeNoteReadPlatformService;

    @BeforeEach
    public void setup() {
        when(initializingBean.afterPropertiesSet()).thenReturn(null);
    }

    @Test
    public void testAfterPropertiesSet() {
        acmeNoteReadPlatformService.afterPropertiesSet();
        assertThat(log.isDebugEnabled()).isFalse();
    }

    @Test
    public void testAfterPropertiesSet_ThrowsException() {
        when(initializingBean.afterPropertiesSet()).thenThrow(new Exception("Test Exception"));
        assertThatThrownBy(() -> acmeNoteReadPlatformService.afterPropertiesSet())
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Test Exception");
    }

    @Test
    public void testRetrieveNote_NullNoteId() {
        NoteData noteData = acmeNoteReadPlatformService.retrieveNote(null, 1L, 1);
        assertThat(noteData).isNull();
    }

    @Test
    public void testRetrieveNote_NullResourceId() {
        NoteData noteData = acmeNoteReadPlatformService.retrieveNote(1L, null, 1);
        assertThat(noteData).isNull();
    }

    @Test
    public void testRetrieveNote_NullNoteTypeId() {
        NoteData noteData = acmeNoteReadPlatformService.retrieveNote(1L, 1L, null);
        assertThat(noteData).isNull();
    }

    @Test
    public void testRetrieveNotesByResource_NullResourceId() {
        List<NoteData> noteDataList = acmeNoteReadPlatformService.retrieveNotesByResource(null, 1);
        assertThat(noteDataList).isEmpty();
    }

    @Test
    public void testRetrieveNotesByResource_NullNoteTypeId() {
        List<NoteData> noteDataList = acmeNoteReadPlatformService.retrieveNotesByResource(1L, null);
        assertThat(noteDataList).isEmpty();
    }

    @Test
    public void testRetrieveNotesByResource_EmptyList() {
        List<NoteData> noteDataList = acmeNoteReadPlatformService.retrieveNotesByResource(1L, 1);
        assertThat(noteDataList).isEmpty();
    }
}
```