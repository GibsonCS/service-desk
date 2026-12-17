package br.dev.gtech.servicedesk.domain.model;

import java.time.Instant;
import java.util.UUID;

import br.dev.gtech.servicedesk.domain.enums.TicketPriority;
import br.dev.gtech.servicedesk.domain.enums.TicketStatus;
import br.dev.gtech.servicedesk.domain.exception.TicketDescriptionException;
import br.dev.gtech.servicedesk.domain.exception.TicketStatusException;
import br.dev.gtech.servicedesk.domain.exception.TicketTitleException;

public class Ticket {
    private final UUID id;
    private final String title;
    private final String description;
    private final TicketStatus status;
    private final TicketPriority priority;
    private final UUID requesterId;
    private final UUID sectorId;
    private final UUID assigneeId;
    private final Instant createdAt;
    private final Instant firstStartedAt;
    private final Instant resolvedAt;
    private final Instant cancelledAt;
    private final Instant archivedAt;

    public Ticket(
            UUID id, String title, String description, TicketStatus status,
            TicketPriority priority, UUID requesterId, UUID sectorId, UUID assigneeId,
            Instant createdAt, Instant firstStartedAt, Instant resolvedAt,
            Instant cancelledAt, Instant archivedAt
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.requesterId = requesterId;
        this.sectorId = sectorId;
        this.assigneeId = assigneeId;
        this.createdAt = createdAt;
        this.firstStartedAt = firstStartedAt;
        this.resolvedAt = resolvedAt;
        this.cancelledAt = cancelledAt;
        this.archivedAt = archivedAt;
    }

    public static Ticket create(
            UUID id, String title, String description, TicketStatus status,
            TicketPriority priority, UUID requesterId, UUID sectorId, UUID assigneeId,
            Instant createdAt, Instant firstStartedAt, Instant resolvedAt,
            Instant cancelledAt, Instant archivedAt) {

        return new Ticket(
                id, title, description, status, priority, requesterId, sectorId, assigneeId,
                createdAt, firstStartedAt, resolvedAt, cancelledAt, archivedAt);
    }

    public static Ticket restore(
            UUID id, String title, String description, TicketStatus status,
            TicketPriority priority, UUID requesterId, UUID sectorId, UUID assigneeId,
            Instant createdAt, Instant firstStartedAt, Instant resolvedAt,
            Instant cancelledAt, Instant archivedAt
    ) {
        return new Ticket(
                id, title, description, status, priority, requesterId, sectorId, assigneeId,
                createdAt, firstStartedAt, resolvedAt, cancelledAt, archivedAt);
    }

    public Ticket withChangedTitleAndDescription(String newTitle, String newDescription) {
        if (newTitle == null || newTitle.isBlank()) {
            throw new TicketTitleException("Título do tícket não pode ser nullo ou vazio!");
        }

        if (newTitle.length() < 10) {
            throw new TicketTitleException("O titulo deve ter no mínimo 10 caracteres");
        }

        if (newDescription == null || newDescription.isBlank()) {
            throw new TicketDescriptionException("Descrição do tícket não pode ser nulla ou vazia!");
        }

        if (newDescription.length() < 10) {
            throw new TicketDescriptionException("O titulo deve ter no mínimo 10 caracteres");
        }

        return new Ticket(id, newTitle, newDescription, status, priority, requesterId, sectorId,
                assigneeId, createdAt, firstStartedAt, resolvedAt, cancelledAt, archivedAt);
    }

    public Ticket withChangedPriority(TicketPriority ticketPriority) {

        if (status.name().equalsIgnoreCase(TicketStatus.CANCELADO.name())) {
            throw new TicketStatusException(
                    "Não é possível alterar prioridade de um ticket cancelado");
        }

        if (status.name().equalsIgnoreCase(TicketStatus.CONCLUIDO.name())) {
            throw new TicketStatusException(
                    "Não é possível alterar prioridade de um ticket concluído");
        }

        if (ticketPriority.name().equalsIgnoreCase(this.priority.name())) {
            throw new TicketStatusException("Ticket já se encontra com o prioridade informada");
        }

        return new Ticket(
                id, title, description, status, ticketPriority, requesterId, sectorId, assigneeId,
                createdAt, firstStartedAt, resolvedAt, cancelledAt, archivedAt);
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public UUID getRequesterId() {
        return requesterId;
    }

    public UUID getSectorId() {
        return sectorId;
    }

    public UUID getAssigneeId() {
        return assigneeId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getFirstStartedAt() {
        return firstStartedAt;
    }

    public Instant getResolvedAt() {
        return resolvedAt;
    }

    public Instant getCancelledAt() {
        return cancelledAt;
    }

    public Instant getArchivedAt() {
        return archivedAt;
    }
}
