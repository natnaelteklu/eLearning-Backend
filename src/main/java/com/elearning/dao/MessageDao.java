package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.elearning.entity.Message;
public interface MessageDao extends  JpaRepository<Message, Long>{

		 @Query(value = "SELECT * FROM message WHERE (sender_id=?1 AND receiver_id=?2)"
		 		+ "OR (sender_id=?2 AND receiver_id=?1) order by datetime_added asc", nativeQuery=true)
		 List<Message> getMessage(String username, String receiver);
	
		 @Transactional
		 void deleteByreceiverId(String id);
	
		@Query(value = "SELECT DISTINCT m.sender_id as userName, u.user_first_name as firstName,u.user_last_name as lastName,u.user_image as userImage FROM message m LEFT JOIN users u on m.sender_id=u.user_name WHERE receiver_id=?1"
				, nativeQuery=true)
		List<GroupUser> getUserGroupSenderUsername(String groupId);
		public static interface GroupUser {
		     String getUserName();
		     String getFirstName();
		     String getLastName();
		     String getUserImage();
		  }
		@Query(value = "SELECT userName FROM " +
	            "(SELECT sender_id AS username, MAX(datetime_added) AS last_interaction FROM message WHERE sender_id = :username OR receiver_id = :username GROUP BY sender_id " +
	            "UNION " +
	            "SELECT receiver_id AS username, MAX(datetime_added) AS last_interaction FROM message WHERE sender_id = :username OR receiver_id = :username GROUP BY receiver_id) " +
	            "ORDER BY last_interaction DESC", nativeQuery=true)
		List<ContactUserName> getUserContactUsername(@Param("username") String username);
		
		public static interface ContactUserName {
		     String getUserName();
		  }
	
		@Query(value = "SELECT message_content as lastMsg, sender_id as sender, receiver_id as reciver FROM message WHERE (sender_id=?1 AND receiver_id=?2)"
				+"OR (sender_id=?2 AND receiver_id=?1) order by datetime_added desc FETCH FIRST 1 ROWS ONLY"
				, nativeQuery=true)
		 LastMessage getLastMessage(String sender, String receiver);
		public static interface LastMessage {	
			 String getLastMsg();
		     String getSender();
		     String getReciver();
		  }

		@Query(value = "SELECT * FROM message WHERE receiver_id=?1 order by datetime_added asc", nativeQuery=true)
		List<Message> getGroupMessage(String groupId);
		
		void deleteByreceiverId(int id);
	
		@Query(value = "SELECT sender_id as sender, receiver_id as receivr, count(*) as totalunread FROM message WHERE (sender_id=?2 AND receiver_id=?1) AND (message_status=0 ) GROUP BY sender_id, receiver_id"
				, nativeQuery=true)
		UnreadMessage getUnreadMessage(String sender, String receiver);
		public static interface UnreadMessage {
		     String getTotalunread();
		     String getSender();
		     String getReceivr();
		  }
		
		 @Query(value = "SELECT * FROM message WHERE receiver_id=?1 order by datetime_added asc", nativeQuery=true)
		List<Message> findByreceiverId(String reciverId);

		Message findByReceiverId(String receiver);
		
		 @Query(value="SELECT count(*) FROM message WHERE receiver_id=?1 AND message_status=0", nativeQuery = true)
		Long getCountAllMessages(String username);

		Message findBymessageContent(String filename);

	
}
