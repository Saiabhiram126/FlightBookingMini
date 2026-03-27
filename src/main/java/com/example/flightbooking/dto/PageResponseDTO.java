package com.example.flightbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Paginated response wrapper")
public class PageResponseDTO<T> {

    @Schema(description = "Page content")
    private List<T> content;

    @Schema(description = "Current page number (0-indexed)", example = "0")
    private int pageNumber;

    @Schema(description = "Page size", example = "20")
    private int pageSize;

    @Schema(description = "Total number of elements", example = "100")
    private long totalElements;

    @Schema(description = "Total number of pages", example = "5")
    private int totalPages;

    @Schema(description = "Is last page", example = "false")
    private boolean isLast;

    @Schema(description = "Is first page", example = "true")
    private boolean isFirst;

    @Schema(description = "Has previous page", example = "false")
    private boolean hasPrevious;

    @Schema(description = "Has next page", example = "true")
    private boolean hasNext;
}
