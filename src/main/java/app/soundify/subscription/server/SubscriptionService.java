package app.courseproject.subscription.server;

import app.courseproject.subscription.model.Subscription;
import app.courseproject.subscription.model.SubscriptionType;
import app.courseproject.subscription.repository.SubscriptionRepository;
import app.courseproject.user.model.User;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public Subscription createDefaultSubscription(User user) {
        Subscription subscription = Subscription.builder()
                .type(SubscriptionType.STANDARD)
                .max_playlists(4)
                .build();

        return subscriptionRepository.save(subscription);
    }
}
