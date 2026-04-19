package nl.ploentuin.ploentuin.dto.planner;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreatePlannerDto {
    @NotBlank(message = "Voeg een titel toe")
    private String title;

    private int rows;
    private int columns;
    private List<PlannerItemPlacementDto> items;
}
