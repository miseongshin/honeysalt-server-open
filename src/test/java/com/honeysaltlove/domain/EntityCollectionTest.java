package com.honeysaltlove.domain;

import com.honeysaltlove.domain.activity.entity.ActivitySource;
import com.honeysaltlove.domain.activity.entity.HoneyActivity;
import com.honeysaltlove.domain.activity.entity.Mission;
import com.honeysaltlove.domain.member.entity.Member;
import com.honeysaltlove.domain.member.entity.Provider;
import com.honeysaltlove.domain.schedule.entity.HoneySchedule;
import com.honeysaltlove.domain.tag.entity.Tag;
import com.honeysaltlove.domain.tip.entity.HoneyThoughtTip;
import com.honeysaltlove.domain.worry.entity.HoneyWorry;
import com.honeysaltlove.global.common.Lang;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 엔티티의 컬렉션(태그 · 링크 · 스케줄 활동)은 읽기 전용으로 제공한다 — DB 없이 도는 테스트
 *
 * @author shinm
 * @since 2026-11-14
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-11-14        shinm              최초 생성
 */
class EntityCollectionTest {

    @Test
    @DisplayName("태그 · 링크 · 스케줄 활동 목록은 밖에서 바꿀 수 없다 — 이름 있는 메서드로만 바꾼다")
    void collectionsAreReadOnly() {
        // given
        Member member = Member.join(Provider.GOOGLE, "g-readonly", "읽기전용테스트", Lang.KO);
        HoneyWorry worry = HoneyWorry.write(member, "읽기 전용 확인", Lang.KO, true, false);
        HoneyThoughtTip tip = HoneyThoughtTip.write(member, worry, "생각", Lang.KO, false);
        HoneyActivity activity = HoneyActivity.create(member, Mission.MOVE, "읽기전용활동", Lang.KO, null,
                ActivitySource.WEB, null);
        HoneySchedule schedule = HoneySchedule.write(member, "읽기전용", "스케줄", Lang.KO, false);
        Tag tag = Tag.create("테스트읽기전용", Lang.KO);

        // when · then
        assertThatThrownBy(() -> member.getTags().add(tag)).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> worry.getTags().add(tag)).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> tip.getUrls().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> tip.getTags().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> activity.getUrls().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> activity.getTags().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> schedule.getItems().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> schedule.getTags().clear()).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("이름 있는 메서드(replaceTags)로는 바꿀 수 있다")
    void replaceTags() {
        // given
        Member member = Member.join(Provider.GOOGLE, "g-replace", "바꾸기테스트", Lang.KO);
        Tag tag = Tag.create("테스트바꾸기", Lang.KO);

        // when
        member.replaceTags(Set.of(tag));

        // then
        assertThat(member.getTags()).containsExactly(tag);
    }
}
